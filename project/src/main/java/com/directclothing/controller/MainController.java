package com.directclothing.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.directclothing.dto.CartUpdateDTO;
import com.directclothing.dto.CartUpdateRequest;
import com.directclothing.dto.EnumModel;
import com.directclothing.dto.Payment_FormData;
import com.directclothing.service.business.CartItem;
import com.directclothing.service.business.Catalog;
import com.directclothing.service.business.DirectClothing;
import com.directclothing.service.order.Order;
import com.directclothing.service.payment.CheckPayment;
import com.directclothing.service.payment.CreditCardPayment;
import com.directclothing.service.payment.PaymentProcessor;
import com.directclothing.service.people.Customer;
import com.directclothing.service.people.WorkerThread;

import jakarta.annotation.PostConstruct;



@Controller
public class MainController {
    
    // Setting up a dummy object for the clothing system and customer
    @Autowired private DirectClothing clothingSystem;
    @Autowired private Customer customer1;
    @Autowired private WorkerThread workerThread;
    @Autowired private PaymentProcessor paymentProcessor;


    @PostConstruct
    public void init() {
        workerThread.start();
        paymentProcessor.start();    
    }
    

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("catalogs", clothingSystem.getCatalogs());
        model.addAttribute("cartItems", customer1.getCart());
        model.addAttribute("cartSize", customer1.getCartSize());
        model.addAttribute("featured", clothingSystem.getCatalogs()[0].getMonthlySpecials());

        return "homepage";
    }

    @GetMapping("/catalog")
    public String directToCatalog(@RequestParam("key") String key, Model model) {

        model.addAttribute("catalogKey", key);
        model.addAttribute("cartItems", customer1.getCart());
        model.addAttribute("cartSize", customer1.getCartSize());

        Catalog chosenCatalog = clothingSystem.getCatalogByKey(key);
        model.addAttribute("normalItems", chosenCatalog.getNormalItems());
        model.addAttribute("monthlySpecials", chosenCatalog.getMonthlySpecials());
        model.addAttribute("closeOuts", chosenCatalog.getCloseOutItems());

        return "catalog";
    }
    
    @PostMapping("/item-added")
    public ResponseEntity<Integer> addItemToCart(@RequestParam("catalog") String catalogKey, @RequestBody String itemSKU) {
        
        Catalog catalog = clothingSystem.getCatalogByKey(catalogKey);
        int qtyInStock = catalog.getItemBySKU(itemSKU).getProduct().getQuantityInStock();
    
        try {
            customer1.addToCart(clothingSystem, itemSKU);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(qtyInStock);
        }

        return ResponseEntity.ok(customer1.getCartSize());
    }

    @PostMapping(value = "/item-removed", consumes="text/plain", produces = "application/json")
    @ResponseBody
    public ResponseEntity<CartUpdateDTO> removeItemFromCart(@RequestBody String itemSKU) {

        try {
            customer1.removeFromCart(itemSKU);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }

        CartUpdateDTO cartUpdate = new CartUpdateDTO(itemSKU, 0, "", "", customer1.getCartFinalPrice().toString(), customer1.getCartSize());

        return ResponseEntity.ok(cartUpdate);
    }

    @GetMapping("/shopping-bag")
    public String directToShoppingBag(Model model) {

        model.addAttribute("clothingSystem", clothingSystem);
        model.addAttribute("shoppingItems", customer1.getCart());        
        model.addAttribute("totalAmount", customer1.getCartFinalPrice());

        EnumModel enumModel = new EnumModel();
        enumModel.setSupportedBanks(CheckPayment.SupportedBanks.BPI);
        enumModel.setSupportedCreditCards(CreditCardPayment.SupportedCreditCards.VISA);

        model.addAttribute("paymentenum", enumModel);
        model.addAttribute("checkNumber", CheckPayment.generateCheckNum());

        return "shoppingbag";
    }

    @PostMapping(value = "/change-qty", consumes = "application/json", produces = "application/json")
    @ResponseBody
    public ResponseEntity<CartUpdateDTO> changeQuantity(@RequestBody CartUpdateRequest data) {
        String itemID = data.getItemID();
        short newQty = data.getNewQty();

        CartItem cartItem = customer1.getCartItemBySKU(itemID);
        int qtyInStock = cartItem.getItem().getQuantityInStock();

        if (qtyInStock < newQty)
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);

        customer1.changeCartItemQty(itemID, newQty);
        CartUpdateDTO cartUpdate = new CartUpdateDTO(itemID, newQty, cartItem.getRawPrice().toString(), 
                                                     cartItem.getFinalPrice().toString(), 
                                                     customer1.getCartFinalPrice().toString(), 
                                                     customer1.getCartSize());

        return ResponseEntity.ok(cartUpdate);
    }

    @PostMapping("/place-order")
    @ResponseBody
    public ResponseEntity<String> placeOrder(@RequestBody Payment_FormData formData, @RequestParam String payMethod) {
        double amount = customer1.getCartFinalPrice().value();

        Order customerOrder = customer1.checkOut();
        clothingSystem.enqueueOrder(customerOrder);
        
        if (payMethod.equals("ccp")) {
            
            CreditCardPayment.SupportedCreditCards creditCard = CreditCardPayment.SupportedCreditCards.valueOf(formData.getCreditCard());

            CreditCardPayment customerPayment = new CreditCardPayment(customerOrder, amount, creditCard, 
                                                                      formData.getCreditCardNumber(), formData.getCvv(), 
                                                                      formData.getCardHolderName());
            clothingSystem.enqueuePayment(customerPayment);
            
        } else if (payMethod.equals("cp")) {

            CheckPayment.SupportedBanks bank = CheckPayment.SupportedBanks.valueOf(formData.getBank());

            CheckPayment customerPayment = new CheckPayment(customerOrder, amount, formData.getDrawer(), customer1, bank, 
                                                            clothingSystem, formData.getAccountNum()); 
            clothingSystem.enqueuePayment(customerPayment);
        }           
        
        return ResponseEntity.ok("Order Placement Complete!");
    }

    @PostMapping("/order-n-payment-update")
    public void getUpdate() {}
}

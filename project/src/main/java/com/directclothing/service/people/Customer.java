package com.directclothing.service.people;

import com.directclothing.dastruc.HashCollection;
import com.directclothing.service.business.CartItem;
import com.directclothing.service.business.DirectClothing;
import com.directclothing.service.business.Item;
import com.directclothing.service.business.Price;
import com.directclothing.service.general.Address;
import com.directclothing.service.general.Date;
import com.directclothing.service.general.RandomID;
import com.directclothing.service.general.RandomID.Type;
import com.directclothing.service.order.Order;
import com.directclothing.service.order.OrderLine;


public class Customer extends Person {
    public static final Customer DEFAULT_CUSTOMER = new Customer();

    private Address shippingAddress = Address.DEFAULT_ADDRESS;
    private Address billingAddress = Address.DEFAULT_ADDRESS;
    private int paymentAttempts = 0;

    private final HashCollection<String, CartItem> cart = new HashCollection<>(CartItem.class);
    private int cartSize = 0;


    public Customer() {
        super();
    }

    public Customer(String name, String phone) {
        super(name, RandomID.generate(Type.CUSTOMER), phone);
    }
    
    public Customer(String name, String phone, Address shippingAddress, Address billingAddress) {
        super(name, RandomID.generate(Type.CUSTOMER), phone);
        this.shippingAddress = shippingAddress;
        this.billingAddress = billingAddress;
    }

    // Setter Methods
    public void setShippingAddress(Address myAddress) {shippingAddress = myAddress;}
    public void setBillingAddress(Address myAddress) {billingAddress = myAddress;}
    
    // Getter Methods
    public Address getShippingAddress() {return shippingAddress;}
    public Address getBillingAddress() {return billingAddress;}
    public int getPaymentAttempts() {return paymentAttempts;}
    public CartItem[] getCart() {return cart.values();}
    public int getCartSize() {return cartSize;}

    public void incrementPaymentAttempts() {this.paymentAttempts++;}
    public void resetPaymentAttempts() {this.paymentAttempts = 0;}

    
    public void addToCart(DirectClothing clothingSystem, String itemID) {
        if (cart.containsKey(itemID)) {
            cart.get(itemID).incrementQuantity();
            
        } else {
            String catalogKey = itemID.substring(0, 7);

            Item addedItem = clothingSystem.getCatalogByKey(catalogKey).getItemBySKU(itemID);
            cart.put(new CartItem(addedItem));
            cartSize++;
        }
    }

    public void changeCartItemQty(String itemID, short qty) {
        if (qty > 0) {
            if (cart.containsKey(itemID))
                cart.get(itemID).setQuantity(qty);
            else
                throw new IllegalArgumentException("Item does not exist in customer cart");

        } else {
            removeFromCart(itemID);
        }
    }

    public void removeFromCart(String itemID) {
        if (cart.remove(itemID) != null)
            cartSize--;
    }

    public Price getCartFinalPrice() {
        Price totalPrice = new Price();

        for (CartItem cartItem : cart.values())
            totalPrice.add(cartItem.getFinalPrice().value());

        return totalPrice;
    }

    public CartItem getCartItemBySKU(String SKU) {
        return cart.get(SKU);
    }

    
    public Order checkOut() {
        OrderLine[] orderLines = new OrderLine[cartSize];
        CartItem[] cartItems = cart.values();

        for (int i=0; i < cartSize; i++)
            orderLines[i] = new OrderLine(cartItems[i].getQuantity(), cartItems[i].getItem());

        return new Order(Date.now(), orderLines, this, Order.Status.PENDING);
    }
}
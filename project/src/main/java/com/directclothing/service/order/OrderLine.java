package com.directclothing.service.order;

import com.directclothing.service.business.Item;
import com.directclothing.service.business.Price;
import com.directclothing.service.business.Price.Operate;


public class OrderLine {
    private int quantity;
    private Item item;


    public OrderLine(int quantity, Item item) {
        this.quantity = quantity;
        this.item = item;
    }

    // Setter Methods
    public void setQuantity(int myQuantity) {quantity = myQuantity; }
    public void setItem(Item myItem) {item = myItem;}

    // Getter Methods
    public int getQuantity() {return quantity;}
    public Item getItem() {return item;}
        
    public Price calcRawPrice() {
        return item.getPrice().operate(quantity, Operate.MULTIPLY);
    }
    public Price calcFinalPrice() {
        return item.getDiscountedPrice().operate(quantity, Operate.MULTIPLY);
    }
}
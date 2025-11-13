package com.directclothing.service.business;


public class CartItem {
    private Item item;
    private short quantity;


    public CartItem() {
        this.item = null;
        this.quantity = 1;
    }
    public CartItem(Item item) {
        this.item = item;
        this.quantity = 1;
    }
    public CartItem(Item item, short quantity) {
        this.item = item;
        this.quantity = quantity;
    }


    public void setItem(Item item) {this.item = item;}
    public void setQuantity(short quantity) {this.quantity = quantity;}
        
    public Item getItem() {return item;}
    public short getQuantity() {return quantity;}

    public String getCartItemSKU() {return item.getSKU();}

    public void incrementQuantity() {quantity++;}
    public void decrementQuantity() {quantity--;}


    public Price getRawPrice() {
        // double price = item.getPrice() * quantity;
    
        // String formatted = String.format("%.2f", price);
        // return Double.parseDouble(formatted);
        return item.getPrice().operate(quantity, Price.Operate.MULTIPLY);
    }

    public Price getFinalPrice() {
        // double price = item.getDiscountedPrice() * quantity;

        // String formatted = String.format("%.2f", price);
        // return Double.parseDouble(formatted);
        return item.getDiscountedPrice().operate(quantity, Price.Operate.MULTIPLY);
    }

    
    @Override
    public boolean equals(Object obj) {
        CartItem otherItem = (CartItem) obj;
        return item.equals(otherItem.getItem());
    }

    @Override
    public int hashCode() {
        return item.hashCode();
    }
}

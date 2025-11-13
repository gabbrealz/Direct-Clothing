package com.directclothing.dto;

public class CartUpdateDTO {
    private String itemID;
    private int newQty;
    private String rawPrice;
    private String discountedPrice;
    private String totalPrice;
    private int cartSize;

    public CartUpdateDTO(String itemID, int newQty, String rawPrice, String discountedPrice, String totalPrice, int cartSize) {
        this.itemID = itemID;
        this.newQty = newQty;
        this.rawPrice = rawPrice;
        this.discountedPrice = discountedPrice;
        this.totalPrice = totalPrice;
        this.cartSize = cartSize;
    }

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }
    public void setNewQty(int newQty) {
        this.newQty = newQty;
    }
    public void setRawPrice(String rawPrice) {
        this.rawPrice = rawPrice;
    }
    public void setDiscountedPrice(String discountedPrice) {
        this.discountedPrice = discountedPrice;
    }
    public void setTotalPrice(String totalPrice) {
        this.totalPrice = totalPrice;
    }
    public void setCartSize(int cartSize) {
        this.cartSize = cartSize;
    }

    

    public String getItemID() {
        return itemID;
    }
    public int getNewQty() {
        return newQty;
    }
    public String getRawPrice() {
        return rawPrice;
    }
    public String getDiscountedPrice() {
        return discountedPrice;
    }
    public String getTotalPrice() {
        return totalPrice;
    }
    public int getCartSize() {
        return cartSize;
    }
}
package com.directclothing.dto;

public class CartUpdateRequest {
    private String itemID;
    private short newQty;

    public CartUpdateRequest(String itemID, short newQty) {
        this.itemID = itemID;
        this.newQty = newQty;
    }

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }
    public void setNewQty(short newQty) {
        this.newQty = newQty;
    }

    public String getItemID() {
        return itemID;
    }
    public short getNewQty() {
        return newQty;
    }
}

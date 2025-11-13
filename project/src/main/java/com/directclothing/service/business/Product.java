package com.directclothing.service.business;

import com.directclothing.service.general.RandomID;
import com.directclothing.service.general.RandomID.Type;
import com.directclothing.service.people.Supplier;


public class Product {
    private String description = "No description available";
    private String productID = RandomID.generate(Type.PRODUCT);
	private int quantityInStock = 0;
    private Supplier supplier = null;
    private String imageLink = "";

    
    public Product() {}

    public Product(String desc, int qty) {
        if (desc != null)
            this.description = desc;
        if (qty >= 0)
            this.quantityInStock = qty;
    }

    public Product(String desc, int qty, String imageLink) {
        if (desc != null)
            this.description = desc;
        if (qty >= 0)
            this.quantityInStock = qty;
        if (imageLink != null)
            this.imageLink = imageLink;
    }

    // Setter Methods
    public void setDescription(String myDesc) {
        if (myDesc != null)
            description = myDesc;
    }
    public void setProductID(String myID) {
        if (!RandomID.checkIfIDExists(myID))
            productID = myID;
    }
    public void setQuantityInStock(int stock) {
        if (stock >= 0)
            quantityInStock = stock;
    }
    public void setSupplier(Supplier mySupplier) {
        supplier = mySupplier;
    }
    public void setImageLink(String image) {
        if (image != null)
            imageLink = image;
        else
            imageLink = "";
    }

    // Getter Methods
    public String getDescription() {return description;}
    public String getProductID() {return productID;}
    public int getQuantityInStock() {return quantityInStock;}
    public Supplier getSupplier() {return supplier;}
    public String getImageLink() {return imageLink;}

    public int addInventory(int newStock) {
        quantityInStock += newStock;
        return quantityInStock;
    }
    public int sellInventory(int soldStock) {
        quantityInStock -= soldStock;
        return quantityInStock;
    }


    @Override public int hashCode() {
        return productID.hashCode();
    }

    @Override public boolean equals(Object obj) {
        Product otherProduct = (Product) obj;
        return productID.equals(otherProduct.getProductID());
    }
}
package com.directclothing.service.business;

import com.directclothing.service.general.RandomID;
import com.directclothing.service.general.RandomID.Type;


public class Item {
    private Product product = new Product();
    private final Price price = new Price(0.0);
    private final Price discountedPrice = new Price(0.0);
    private double discount = 0.0;

    private String SKU = RandomID.generate(Type.CATALOG_ITEM);
    private Catalog.Section section = Catalog.Section.NORMAL_ITEM;

    
    public Item() {}

    public Item(Product product, double price) {
        this.product = product;
        this.price.setValue(price);
        this.discountedPrice.setValue(price);
    }

    public Item(Product product, double price, double discount) {
        this.product = product;
        this.price.setValue(price);
        this.discount = discount;
        this.discountedPrice.setValue(this.price.operate(discount, Price.Operate.DISCOUNT).value());
    }

    public Item(Product product, double price, Catalog.Section section, double discount) {
        this.product = product;

        this.price.setValue(price);
        this.discount = discount;
        this.discountedPrice.setValue(this.price.operate(discount, Price.Operate.DISCOUNT).value());

        this.section = section;
    }


    // Setter Methods
    public void setSKU(String SKU) {this.SKU = SKU;}
    public void setProduct(Product theProduct) {this.product = theProduct;}
    public void setSection(Catalog.Section section) {this.section = section;}

    public void setPrice(double price) {
        this.price.setValue(price);
        this.discountedPrice.setValue(this.price.operate(discount, Price.Operate.DISCOUNT).value());
    }
    public void setDiscount(double discount) {
        this.discount = discount;
        this.discountedPrice.setValue(this.price.operate(discount, Price.Operate.DISCOUNT).value());
    }

    // Getter Methods
    public Product getProduct() {return product;}
    public Price getPrice() {return price;}
    public double getDiscount() {return discount;}
    public Catalog.Section getSection() {return section;}
    public String getSKU() {return SKU;} // sku getter
    public int getQuantityInStock() {return product.getQuantityInStock();}

    public Price getDiscountedPrice() {
        // String formatted = String.format("%.2f", discountedPrice);
        // return Float.parseFloat(formatted);
        return discountedPrice;
    }


    @Override
    public int hashCode() {
        return SKU.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        Item otherItem = (Item) obj;
        return SKU.equals(otherItem.getSKU());
    }
}

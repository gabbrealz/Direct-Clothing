package com.directclothing.service.people;

import com.directclothing.dastruc.HashCollection;
import com.directclothing.service.business.Product;
import com.directclothing.service.general.Address;
import com.directclothing.service.general.RandomID;
import com.directclothing.service.general.RandomID.Type;

public class Supplier extends Person {
    public static final Supplier DEFAULT_SUPPLIER = new Supplier();
    
    private Address address = Address.DEFAULT_ADDRESS;
    private final HashCollection<String, Product> products = new HashCollection<>(Product.class);  // Key: product id

    
    public Supplier() {
        super("No name available", "No ID provided", "Phone No. not provided");
    }

    public Supplier(String name, Address address, String phone, Product[] products) {
        super(name, RandomID.generate(Type.SUPPLIER), phone);

        if (address != null)
            this.address = address;

        for (Product product : products) {
            this.products.put(product);
            product.setSupplier(this);
        }
    }

    // Setter Methods
    public void setAddress(Address myAddress) {
        if (myAddress != null)
            address = myAddress;
    }

    public void setProducts(Product[] products) {
        if (products != null) {
            for (Product product : this.products.toArray())
                product.setSupplier(DEFAULT_SUPPLIER);
                
            this.products.clear();
    
            for (Product product : products) {
                this.products.put(product);
                product.setSupplier(this);
            }
        }
    }
    
    // Getter Methods
    public Address getAddress() {return address;}
    public Product[] getProducts() {return products.toArray();}

    public void addProduct(Product newProduct) {
        if (newProduct != null) {
            products.put(newProduct);
            newProduct.setSupplier(this);
        }
    }
    public void removeProduct(String productID) {products.remove(productID);}
}
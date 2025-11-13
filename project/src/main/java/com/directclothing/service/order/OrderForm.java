package com.directclothing.service.order;

import com.directclothing.service.general.Address;
import com.directclothing.service.general.Date;
import com.directclothing.service.people.Customer;


public class OrderForm {
    private Customer customer;
    private OrderLine[] items;
    private Address shippingAddress;
    private Address billingAddress;
    private Date orderDate;

    public OrderForm(Customer customer, OrderLine[] items, Address shippingAddress, Address billingAddress, Date orderDate) {
        this.customer = customer;
        this.items = items;
        this.shippingAddress = shippingAddress;
        this.billingAddress = billingAddress;
        this.orderDate = orderDate; 
    }
  
    public Customer getCustomer() { return customer; }
    public OrderLine[] getItems() { return items; }
    public Address getShippingAddress() { return shippingAddress; }
    public Address getBillingAddress() { return billingAddress; }
    public Date getOrderDate() { return orderDate; }

    public void setCustomer(Customer customer) { this.customer = customer; }
    public void setItems(OrderLine[] items) { this.items = items; }
    public void setShippingAddress(Address shippingAddress) { this.shippingAddress = shippingAddress; }
    public void setBillingAddress(Address billingAddress) { this.billingAddress = billingAddress; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }
}
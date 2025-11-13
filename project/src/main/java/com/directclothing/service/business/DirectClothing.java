package com.directclothing.service.business;

import com.directclothing.dastruc.HashCollection;
import com.directclothing.dastruc.Queue;
import com.directclothing.service.order.Order;
import com.directclothing.service.payment.PaymentInterface;


// This class acts as a dummy class to store catalogs
public final class DirectClothing {
    private Price funds = new Price(1000.00);

    private final HashCollection<String, Catalog> currentCatalogs = new HashCollection<>(Catalog.class);
    private final Queue<Order> orderQueue = new Queue<>(Order.class);
    private final Queue<PaymentInterface> paymentQueue = new Queue<>(PaymentInterface.class);
    

    public synchronized void enqueueOrder(Order newOrder) {orderQueue.add(newOrder);}
    public synchronized Order dequeueOrder() {return orderQueue.poll();}
    public synchronized boolean orderQueueIsEmpty() {return orderQueue.isEmpty();}
    public synchronized Order peekOrderQueue() {return orderQueue.peek();}

    public synchronized void enqueuePayment(PaymentInterface newPayment) {paymentQueue.add(newPayment);}
    public synchronized PaymentInterface dequeuePayment() {return paymentQueue.poll();}
    public synchronized boolean paymentQueueIsEmpty() {return paymentQueue.isEmpty();}
    public synchronized PaymentInterface peekPaymentQueue() {return paymentQueue.peek();}


    // Setter Methods
    public void setFunds(double newFunds) {funds.setValue(newFunds);}

    // Getter Methods
    public Price getFunds() {return funds;}
    public Catalog[] getCatalogs() {return currentCatalogs.values();}


    public Catalog getCatalogByKey(String key) {
        return currentCatalogs.get(key.substring(0, 7));
    }

    // Add to funds or take from funds
    public void addToFunds(double amount) {
        funds.setValue(funds.add(amount));
    }
    public void takeFromFunds(double amount) {
        funds.setValue(funds.subtract(amount));
    }

    // Add to list of catalogs or take from list of catalogs
    public void addToCatalogs(Catalog newCatalog) {currentCatalogs.put(newCatalog);}

    public void takeFromCatalogs(String catalogKey) {
        currentCatalogs.remove(catalogKey);
    }

}
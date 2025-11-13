package com.directclothing.service.people;

import com.directclothing.service.order.Order;
import com.directclothing.service.order.OrderLine;


public class OrderTaker extends Employee implements Worker {
    private Order orderToProcess;

    public OrderTaker(String name, String phone, int SSN) {
        super(name, phone, SSN);
    }


    @Override
    public void startWork() {processStep = 1;}

    @Override
    public void setWorkload(Order order) {this.orderToProcess = order;}

    public Order getOrderToProcess() {return orderToProcess;}


    @Override
    public void doWork() {

        if (orderToProcess.getStatus() == Order.Status.CANCELLED) {
            orderToProcess = null;
            processStep = 0;
            return;
        }

    
        switch (processStep) {
            case 1: 
                System.out.println(getName() + ": Processing info for Order ID -> " + orderToProcess.getOrderID());
                processInfo(); 
                break;
            case 2:
                System.out.println(getName() + ": Confirming payment for Order ID -> " + orderToProcess.getOrderID());
                waitForPayment();    
                break;
            case 3:
                System.out.println(getName() + ": Checking inventory for Order ID -> " + orderToProcess.getOrderID());
                checkInventory(); 
                break;
            case 4: 
                System.out.println(getName() + ": Allocating stock for Order ID -> " + orderToProcess.getOrderID());
                allocateStock(); 
                break;
            case 5: 
            System.out.println(getName() + ": Completing Work for Order ID -> " + orderToProcess.getOrderID());
                completeWork(); 
                break;
            default: break;
        }
    }

    @Override
    public void completeWork() {
        orderToProcess.setStatus(Order.Status.COMPLETED);

        orderToProcess = null;
        processStep = 0;
    }
    
    @Override
    public boolean isOccupied() {return orderToProcess != null;}


    public void processInfo() {
        processStep++;
    }


    public void waitForPayment() {
        if (orderToProcess.getStatus() == Order.Status.AWAITING_FULFILLMENT)
            processStep++;
    }

    public void checkInventory() {

        for (OrderLine line : orderToProcess.getItemsOrdered())

            if (line.getItem().getProduct().getQuantityInStock() < line.getQuantity()) {
                orderToProcess.setStatus(Order.Status.CANCELLED);
            }
        
        processStep++;
    }

    public void allocateStock() {
        for (OrderLine line : orderToProcess.getItemsOrdered())
            line.getItem().getProduct().sellInventory(line.getQuantity());

        processStep++;
    }
}

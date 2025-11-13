package com.directclothing.service.payment;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.directclothing.service.business.DirectClothing;
import com.directclothing.service.order.Order;
import com.directclothing.service.people.Customer;


public class CheckPayment extends Payment implements PaymentInterface {
    private final String drawerName;
    private final Customer drawer; // The customer who wrote the check
    private final SupportedBanks drawee; // The bank instructed to pay funds
    private final DirectClothing payee; // The business getting paid
    private final String checkNumber;
    private final String routingNumber;
    private final String accountNumber;

    private static int checkBatchNum = 1;

    public CheckPayment(Order order, double amt, String drawerName, Customer drawer, SupportedBanks drawee, DirectClothing payee, String accountNumber) {
        super(amt);
        this.drawerName = drawerName;
        this.drawer = drawer;
        this.drawee = drawee;
        this.payee = payee;
        this.accountNumber = accountNumber;
        this.checkNumber = generateCheckNum();
        this.routingNumber = Integer.toString(drawee.getRoutingNumber());
        setOrderToPayFor(order);
    }

    // Getter Methods
    public Customer getDrawer() {return drawer;}
    public SupportedBanks getDrawee() {return drawee;}
    public DirectClothing getPayee() {return payee;}
    public String getCheckNumber() {return checkNumber;}
    public String getRoutingNumber() {return routingNumber;}
    public String getAccountNumber() {return accountNumber;}


    @Override
    public boolean verify() {
        boolean result = isValidAccountNum() && isValidDrawerName() && routingNumber != null;

        if (result)
            setStatus(Status.COMPLETE);
        else
            setStatus(Status.REFUSED);

        return result;
    }

    @Override
    public void continueOrderProcess() {
        System.out.println("Payment for Order ID: " + getOrderToPayFor().getOrderID() + ", VERIFIED!");
        this.getOrderToPayFor().setStatus(Order.Status.AWAITING_FULFILLMENT);
    }

    @Override
    public void cancelOrderProcess() {
        System.out.println("Order cancelled for Order ID: " + getOrderToPayFor().getOrderID() + ", PAYMENT FAILURE!");
        getOrderToPayFor().setStatus(Order.Status.CANCELLED);
    }

    public static String generateCheckNum() {
        return String.format("%06d", checkBatchNum++);
    }


    public boolean isValidDrawerName() {
        Pattern nameFormat = Pattern.compile("[^a-zA-Z ]");
        Matcher matcher = nameFormat.matcher(drawerName);
        
        return !matcher.matches();
    }

    public boolean isValidAccountNum() {
        Pattern numFormat = Pattern.compile("^\\d{10}$");
        Matcher matcher = numFormat.matcher(accountNumber);

        return matcher.matches();
    }


    public static enum SupportedBanks {
        Metrobank(129401887, "Metrobank"), 
        Union_Bank(128550823, "Union Bank"), 
        BPI(124005744, "BPI"), 
        BDO(122603201, "BDO"),
        PNB(127045287, "Philippine National Bank"), 
        AUB(120234908, "Asia United Bank"), 
        RCBC(126487965, "RCBC"), 
        Security_Bank(127628391, "Security Bank"),
        Citibank(128953580, "Citibank"), 
        Landbank(123464521, "Landbank");

        private final int routingNumber;
        private final String displayName;

        SupportedBanks(int routingNum, String displayName) {
            this.routingNumber = routingNum;
            this.displayName = displayName;
        }

        public int getRoutingNumber() {return routingNumber;}
        public String getDisplayName() {return displayName;}
    }
}  

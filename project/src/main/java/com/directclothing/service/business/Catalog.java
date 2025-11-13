package com.directclothing.service.business;

import com.directclothing.dastruc.HashCollection;
import com.directclothing.service.general.Date;
import com.directclothing.service.general.RandomID;
import com.directclothing.service.general.RandomID.Type;


public class Catalog {
    private String name = "Unknown";
    private String key = RandomID.generate(Type.CATALOG_KEY);
    private Date dateProduced = Date.now();

    private final HashCollection<String, Item> normalItems = new HashCollection<>(Item.class);
    private final HashCollection<String, Item> monthlySpecials = new HashCollection<>(Item.class);
    private final HashCollection<String, Item> closeOuts = new HashCollection<>(Item.class);


    public Catalog() {}

    public Catalog(String name, Item[] catalogItems, Date dateProduced) {
        this.name = name;
        this.dateProduced = dateProduced;

        StringBuilder newSKU;

        for (Item item : catalogItems) {
            newSKU = new StringBuilder(key + "-");
            changeItemSKU(newSKU, item);

            switch (item.getSection()) {
                case NORMAL_ITEM: normalItems.put(item); break;
                case MONTHLY_SPECIAL: monthlySpecials.put(item); break;
                case CLOSEOUT_ITEM: closeOuts.put(item); break;
            }
        }
    }

    // Setter Methods
    public void setName(String myName) {name = myName;}
    public void setKey(String myKey) {key = myKey;}
    public void setItems(Item[] catalogItems) {
        normalItems.clear();
        monthlySpecials.clear();
        closeOuts.clear();
        StringBuilder newSKU = new StringBuilder(key + "-");
        
        for (Item item : catalogItems) {
            newSKU.setLength(8);
            changeItemSKU(newSKU, item);

            switch (item.getSection()) {
                case NORMAL_ITEM: normalItems.put(item); break;
                case MONTHLY_SPECIAL: monthlySpecials.put(item); break;
                case CLOSEOUT_ITEM: closeOuts.put(item); break;
            }
        }
    }
    
    public void setNormalItems(Item[] catalogItems) {
        normalItems.clear();
        StringBuilder newSKU = new StringBuilder(key + "-");
        
        for (Item item : catalogItems) {
            newSKU.setLength(8);
            changeItemSKU(newSKU, item);

            normalItems.put(item);
        }
    }

    public void setMonthlySpecials(Item[] catalogItems) {
        monthlySpecials.clear();
        StringBuilder newSKU = new StringBuilder(key + "-");

        for (Item item : catalogItems) {
            newSKU.setLength(8);
            changeItemSKU(newSKU, item);


            monthlySpecials.put(item);
        }
    }

    public void setCloseOuts(Item[] catalogItems) {
        closeOuts.clear();
        StringBuilder newSKU = new StringBuilder(key + "-");

        for (Item item : catalogItems) {
            newSKU.setLength(8);
            changeItemSKU(newSKU, item);

            closeOuts.put(item);
        }
    }

    public void addItems(Item[] catalogItems) {
        StringBuilder newSKU = new StringBuilder(key + "-");

        for (Item item : catalogItems) {
            newSKU.setLength(8);
            changeItemSKU(newSKU, item);

            switch (item.getSection()) {
                case NORMAL_ITEM: normalItems.put(item); break;
                case MONTHLY_SPECIAL: monthlySpecials.put(item); break;
                case CLOSEOUT_ITEM: closeOuts.put(item); break;
            }
        }

    }
    public void setDateProduced(Date myDate) {dateProduced = myDate;}

    // Getter Methods
    public String getName() {return name;}
    public String getKey() {return key;}
    public Item[] getNormalItems() {return normalItems.values();}
    public Item[] getMonthlySpecials() {return monthlySpecials.values();}
    public Item[] getCloseOutItems() {return closeOuts.values();}
    public Date getDateProduced() {return dateProduced;}
    

    public double getItemPrice(String itemID) {
        if (normalItems.containsKey(itemID)) {return normalItems.get(itemID).getPrice().value();}
        else if (monthlySpecials.containsKey(itemID)) {return monthlySpecials.get(itemID).getPrice().value();}
        else if (closeOuts.containsKey(itemID)) {return closeOuts.get(itemID).getPrice().value();}
        
        return 0.00f;
    }

    public double getItemDiscount(String itemID) {
        if (normalItems.containsKey(itemID)) {return normalItems.get(itemID).getDiscount();}
        else if (monthlySpecials.containsKey(itemID)) {return monthlySpecials.get(itemID).getDiscount();}
        else if (closeOuts.containsKey(itemID)) {return closeOuts.get(itemID).getDiscount();}
    
        return 0.00f;
    }

    public double getDiscountedPrice(String itemID) {
        return getItemBySKU(itemID).getDiscountedPrice().value();
    }

    // Remove Methods
    public void removeItem(String itemID) {
        if (normalItems.containsKey(itemID)) {normalItems.remove(itemID);}
        else if (monthlySpecials.containsKey(itemID)) {monthlySpecials.remove(itemID);}
        else if (closeOuts.containsKey(itemID)) {closeOuts.remove(itemID);}
    }

    public Item getItemBySKU(String sku) {

        if (normalItems.containsKey(sku)) return normalItems.get(sku);
        else if (monthlySpecials.containsKey(sku)) return monthlySpecials.get(sku);
        else if (closeOuts.containsKey(sku)) return closeOuts.get(sku);
        
        return null;
    }
    
    // Gets the time difference in months between two dates
    public int getTimeDelta(Date otherDate) {
        return this.dateProduced.getIntValue() - otherDate.getIntValue();
    }


    private static void changeItemSKU(StringBuilder sb, Item item) {
        if (item.getSKU().substring(0, 3).equals("CAT"))
            item.setSKU(sb.append(item.getSKU().substring(8)).toString());
        else
            item.setSKU(sb.append(item.getSKU()).toString());
    }


    @Override
    public int hashCode() {
        return key.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        Catalog catalog = (Catalog) obj;
        return key.equals(catalog.getKey());
    }


    public static enum Section {
        NORMAL_ITEM,
        MONTHLY_SPECIAL,
        CLOSEOUT_ITEM
    }
}

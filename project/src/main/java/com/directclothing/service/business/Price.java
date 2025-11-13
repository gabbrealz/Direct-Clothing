package com.directclothing.service.business;

/*
 * Represents price using only integers
 * Uses fixed-point arithmetic to ensure precision
 * 
 * (i.e. with doubles, 0.10 + 0.20 + 0.30 = 0.5999999)
 * (with fixed-point arithmetic, 0.10 + 0.20 + 0.30 = 0.60)
 * 
 */

public class Price {
    private static final int SCALING_FACTOR = 100;
    private int value = 0;


    public Price() {}
    
    public Price(double value) {
        this.value = (int) Math.round(value * SCALING_FACTOR);
    }

    private Price(int value) {
        this.value = value;
    }


    public String toString() {
        return String.format("%,3.2f", value());
    }


    public double add(double val) {
        value = value + (int) Math.round(val * SCALING_FACTOR);
        return (double) value / SCALING_FACTOR;
    }

    public double subtract(double val) {
        value = value - (int) Math.round(val * SCALING_FACTOR);
        return (double) value / SCALING_FACTOR;
    }

    public double multiplyBy(double val) {
        long result = value * Math.round(val * SCALING_FACTOR);
        value = (int) (result / SCALING_FACTOR);

        return (double) value / SCALING_FACTOR;
    }

    public double discountedBy(double val) {
        long result = value * (10000 - (int) Math.round(val * 100));
        value = roundOff((int) (result / 1000)) / 10;

        return (double) value / SCALING_FACTOR;
    }

    public void setValue(double val) {
        value = (int) Math.round(val * SCALING_FACTOR);
    }


    public Price operate(double val, Operate operation) {
        int result = 0;

        switch (operation) {
            case ADD:
                result = value + (int) Math.round(val * SCALING_FACTOR);
                break;

            case SUBTRACT:
                result = value - (int) Math.round(val * SCALING_FACTOR);
                break;

            case MULTIPLY:
                long product = value * Math.round(val * SCALING_FACTOR);
                result = (int) (product / SCALING_FACTOR);
                break;

            case DISCOUNT:
                long discounted = value * (10000 - Math.round(val * 100));
                result = roundOff((int) (discounted / 1000)) / 10;
                break;
        }

        return new Price(result);
    }
    

    public double value() {return (double) value / SCALING_FACTOR;}


    private static int roundOff(int val) {
        int lastDigit = (int) (val % 10);

        if (lastDigit > 4)
            return val + 10 - lastDigit;
    
        return val - lastDigit;
    }


    public static enum Operate {
        ADD, SUBTRACT, MULTIPLY, DISCOUNT
    }
}

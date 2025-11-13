package com.directclothing.service.general;

import java.util.Random;

import com.directclothing.dastruc.HashCollection;


public class RandomID {
    private static final HashCollection<String, String> existingIDs = new HashCollection<>(String.class);
    private static final Random rng = new Random();


    public static String generate(Type idType) {
        StringBuilder id = new StringBuilder();

        switch (idType) {
            case ORDER, PAYMENT:
                for (int i=0; i < 12; i++) {
                    if (rng.nextBoolean()) 
                        id.append((char) rng.nextInt(48, 58));
                    else 
                        id.append((char) rng.nextInt(65, 91));
                }
                break;

            case CATALOG_ITEM, PRODUCT:
                for (int i=0; i < 6; i++) {
                    if (rng.nextBoolean()) 
                        id.append((char) rng.nextInt(48, 58));
                    else 
                        id.append((char) rng.nextInt(65, 91));
                }
                break;

            case CATALOG_KEY:
                id.append("CAT");
                for (int i=0; i < 4; i++) {
                    id.append((char) rng.nextInt(48, 58));
                }
                break;

            case CUSTOMER:
                for (int i=0; i < 6; i++) {
                    id.append((char) rng.nextInt(48, 58));
                }
                break;
            
            case EMPLOYEE:
                id.append("EMP");
                for (int i=0; i < 6; i++) {
                    id.append((char) rng.nextInt(48, 58));
                }
                break;

            case SUPPLIER:
                id.append("SUP");
                for (int i=0; i < 6; i++) {
                    id.append((char) rng.nextInt(48, 58));
                }
                break;
        }
        
        return id.toString();
    }

    public static boolean checkIfIDExists(String id) {
        return existingIDs.containsKey(id);
    }


    private RandomID() {}


    public static enum Type {
        ORDER, PAYMENT, CATALOG_ITEM, 
        PRODUCT, CATALOG_KEY, CUSTOMER,
        EMPLOYEE, SUPPLIER
    }
}

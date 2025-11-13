package com.directclothing.service.people;

import com.directclothing.service.general.RandomID;
import com.directclothing.service.general.RandomID.Type;


public class Employee extends Person {
    protected int SSN;
    protected int processStep = 0;


    public Employee(String name, String phone, int SSN) {
        super(name, RandomID.generate(Type.EMPLOYEE), phone);
        this.SSN = SSN;
    }

    // Setter Methods
    public void setSSN(int mySSN) {SSN = mySSN;}

    // Getter Methods
    public int getSSN() {return SSN;}
}
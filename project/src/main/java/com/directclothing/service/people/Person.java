package com.directclothing.service.people;

public class Person {
    private String name = "No name provided";
    private String ID = "No ID provided";
    private String phone = "Phone No. not provided";

    
    public Person() {}

    public Person(String ID) {
        if (ID != null)
            this.ID = ID;
    }
    public Person(String name, String ID, String phone) {
        if (name != null)
            this.name = name;
        if (ID != null)
            this.ID = ID;
        if (phone != null)
            this.phone = phone;
    }

    // Setter Methods
    public void setName(String name) {
        if (name != null)
            this.name = name;
    }
    public void setID(String ID) {
        if (ID != null)
            this.ID = ID;
    }
    public void setPhone(String phone) {
        if (phone != null)
            this.phone = phone;
    }

    // Getter Methods
    public String getName() {return name;}
    public String getID() {return ID;}
    public String getPhone() {return phone;}
}
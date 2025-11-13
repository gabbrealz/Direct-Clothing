package com.directclothing.service.general;

final public class Address {
    public static final Address DEFAULT_ADDRESS = new Address();

    private String addressLine1 = null;
	private String addressLine2 = null;
	private String city = null;
	private Integer zipCode = null;
	private String state = null;
	private String country = null;

    
    public Address() {}

    public Address(String adln1, String adln2, String city, int zipCode, String state, String country) {
        this.addressLine1 = adln1;
        this.addressLine2 = adln2;
        this.city = city;
        this.zipCode = zipCode;
        this.state = state;
        this.country = country;
    }
    
    public String toString() {
        StringBuilder fullAddress = new StringBuilder(addressLine1);

        fullAddress.append(", ");
        fullAddress.append(addressLine2);
        fullAddress.append(", ");
        fullAddress.append(city);
        fullAddress.append(" City, ");
        fullAddress.append(zipCode.toString());
        fullAddress.append(" ");
        fullAddress.append(state);
        fullAddress.append(", ");
        fullAddress.append(country);
        
        return fullAddress.toString();
    }

	// Setter Methods
    public void setAddressLine1(String addressLine) {addressLine1 = addressLine;}
    public void setAddressLine2(String addressLine) {addressLine2 = addressLine;}
    public void setCity(String theCity) {city = theCity;}
    public void setState(String theState) {state = theState;}
    public void setZipCode(int zip) {zipCode = zip;}
    public void setCountry(String theCountry) {country = theCountry;}

    // Getter Methods
    public String getAddressLine1() {return addressLine1;}
    public String getAddressLine2() {return addressLine2;}
    public String getCity() {return city;}
    public String getState() {return state;}
    public int getZipCode() {return zipCode;}
    public String getCountry() {return country;}
}
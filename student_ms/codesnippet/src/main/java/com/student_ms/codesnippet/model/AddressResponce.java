package com.student_ms.codesnippet.model;

public class AddressResponce {
    private long addressId;
    private String street;
    private String city;

    private String message;

    public AddressResponce(){
    }
    public AddressResponce(String message) {
        this.message = message;
    }

    public AddressResponce(long addressId, String street, String city) {
        this.addressId = addressId;
        this.street = street;
        this.city = city;
    }



    public long getAddressId() {
        return addressId;
    }
    public void setAddressId(long addressId) {
        this.addressId = addressId;
    }
    public String getStreet() {
        return street;
    }
    public void setStreet(String street) {
        this.street = street;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}

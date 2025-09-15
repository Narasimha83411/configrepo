package com.address_ms.codesnippet.model;

public class CreatAddressRequest {


    private String city;
    private String street;

    public CreatAddressRequest() {
    }

    public CreatAddressRequest(String city, String street) {
        this.city = city;
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }
}

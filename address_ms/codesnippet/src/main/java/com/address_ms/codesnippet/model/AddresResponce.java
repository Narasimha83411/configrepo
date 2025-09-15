package com.address_ms.codesnippet.model;

public class AddresResponce {
    private Long addressId;
    private String city;
    private String street;

    public AddresResponce() {
    }

    public AddresResponce(Long addressId,String city, String street) {
        this.addressId=addressId;
        this.city = city;
        this.street = street;
    }

    public Long getAddressId() {
        return addressId;
    }

    public void setAddressId(Long addressId) {
        this.addressId = addressId;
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

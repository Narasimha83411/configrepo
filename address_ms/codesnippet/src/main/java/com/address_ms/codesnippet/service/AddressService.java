package com.address_ms.codesnippet.service;

import com.address_ms.codesnippet.model.AddresResponce;
import com.address_ms.codesnippet.model.Address;
import com.address_ms.codesnippet.model.CreatAddressRequest;

import com.address_ms.codesnippet.repository.AddresRepo;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AddressService {

    private final AddresRepo addresRepo;

    public AddressService(AddresRepo addresRepo) {
        this.addresRepo = addresRepo;
    }

    public AddresResponce creatAddress(CreatAddressRequest creatAddressRequest){
        Address address = new Address();
        address.setCity(creatAddressRequest.getCity());

        address.setStreet(creatAddressRequest.getStreet());

        addresRepo.save(address);
        AddresResponce addresResponce = new AddresResponce();
        addresResponce.setCity(creatAddressRequest.getCity());
        addresResponce.setStreet(creatAddressRequest.getStreet());

        return addresResponce;
    }
    public AddresResponce getaddressbyid(Long id){
        var obj = addresRepo.findById(id).get();
       return  new AddresResponce(obj.getId(),obj.getCity(), obj.getStreet());

    }

}

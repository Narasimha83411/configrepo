package com.address_ms.codesnippet.controller;

import com.address_ms.codesnippet.model.AddresResponce;
import com.address_ms.codesnippet.model.Address;
import com.address_ms.codesnippet.model.CreatAddressRequest;
import com.address_ms.codesnippet.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.logging.LogManager;

@RestController
@RequestMapping("/address")
public class Addresscontroller {
    @Autowired
    AddressService  addressService;

    @PostMapping("/creat")
    public AddresResponce creatAddress(@RequestBody  CreatAddressRequest creatAddressRequest){
       return  addressService.creatAddress(creatAddressRequest);
    }
    @GetMapping("/{id}")
    public AddresResponce getAddressByid(@PathVariable Long id){
      return   addressService.getaddressbyid(id);

    }

}

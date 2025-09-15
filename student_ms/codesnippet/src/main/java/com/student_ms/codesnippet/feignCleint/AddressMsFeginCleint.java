package com.student_ms.codesnippet.feignCleint;

import com.student_ms.codesnippet.model.AddressResponce;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(
//        name = "address-client",
//        url = "${address.service.url}",
//        path = "/address"
//        )
//@FeignClient(name = "addressms",path = "/address") // student service directly call the address
//public interface AddressMsFeginCleint {
//    @GetMapping("/{id}")
//    AddressResponce getAddressByid(@PathVariable Long id);
//
//}

@FeignClient(name = "apigateway",path = "/addressms/address")
public interface AddressMsFeginCleint {
    @GetMapping("/{id}")
    AddressResponce getAddressByid(@PathVariable Long id);

}

//🔁 Full Request Flow
//        Student Service calls GET /addressms/address/{id} via Feign.
//        Feign sends the request to api-gateway.
//        API Gateway routes /addressms/** to the addressms microservice.
// Address Service handles /address/{id} and returns the response.
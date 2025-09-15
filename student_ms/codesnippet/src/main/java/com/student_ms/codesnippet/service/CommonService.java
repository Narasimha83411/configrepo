package com.student_ms.codesnippet.service;

import com.student_ms.codesnippet.feignCleint.AddressMsFeginCleint;
import com.student_ms.codesnippet.model.AddressResponce;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;



@Service
public class CommonService {
    private static final org.slf4j.Logger logger = LoggerFactory.getLogger(CommonService.class);
    int count=1;

    @Autowired
    AddressMsFeginCleint addressMsFeginCleint;
    @CircuitBreaker(name = "addressServiceCB",fallbackMethod = "fllbackgetAddressByid")
    public  AddressResponce getAddressByid( Long id){
        logger.info("count:"+ count);
        count++;
        AddressResponce addressResponce = addressMsFeginCleint.getAddressByid(id);
        return addressResponce;
    }
    public AddressResponce fllbackgetAddressByid(Long id,Throwable th){
        logger.info("ERROR your server is not responding ++++++++"+th);
        AddressResponce addressResponce =  new AddressResponce();
        addressResponce.setMessage("ADDRESS SERVICE IN NOT RESPONDING");



        return addressResponce;
    }
}

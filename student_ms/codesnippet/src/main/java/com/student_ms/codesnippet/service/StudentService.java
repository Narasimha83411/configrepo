package com.student_ms.codesnippet.service;

import com.student_ms.codesnippet.feignCleint.AddressMsFeginCleint;
import com.student_ms.codesnippet.model.Student;
import com.student_ms.codesnippet.model.StudentResponce;
import com.student_ms.codesnippet.model.StudentcreatRequest;
import com.student_ms.codesnippet.repository.StudentRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class StudentService {
    @Autowired
    StudentRepo studentRepo;
    @Autowired
    AddressMsFeginCleint addressMsFeginCleint;
    @Autowired
    CommonService commonService;

//    WebClient webClient;
    public StudentResponce creatStudent(StudentcreatRequest studentcreatRequest){
        Student student =new Student();
        student.setFirstName(studentcreatRequest.getFirstName());
        student.setLastName(studentcreatRequest.getLastName());
        student.setAddressId(studentcreatRequest.getAddressId());

        student =studentRepo.save(student);
        StudentResponce responce = new StudentResponce(student,commonService.getAddressByid(student.getAddressId()));

        //StudentResponce responce = new StudentResponce(student,addressMsFeginCleint.getAddressByid(student.getAddressId()));

//        StudentResponce responce = new StudentResponce(student,getaddressbyId(student.getAddressId()));
        return responce ;
    }

    public StudentResponce getStudentByid(Long id){
        Student student = studentRepo.findById(id).get();
        StudentResponce studentResponce =  new StudentResponce(student,commonService.getAddressByid(student.getAddressId()));
//        StudentResponce studentResponce =  new StudentResponce(student,addressMsFeginCleint.getAddressByid(student.getAddressId()));
//        StudentResponce studentResponce = new StudentResponce(student,getaddressbyId(student.getAddressId()));

        return studentResponce;
    }












//    public AddressResponce getaddressbyId(Long id){
//        Mono<AddressResponce> addressResponceMono =  webClient.get().uri("/address/"+id).retrieve().bodyToMono(AddressResponce.class);
//
//         return addressResponceMono.block();
//    }//


}

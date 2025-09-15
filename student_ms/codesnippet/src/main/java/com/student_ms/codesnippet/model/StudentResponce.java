package com.student_ms.codesnippet.model;

public class StudentResponce {
    private Long studentId;
    private String firstName;
    private String lastName;
    private AddressResponce addressResponce;

    public StudentResponce() {

    }


    public StudentResponce(Student student,AddressResponce addressResponce1) {
        this.studentId = student.getStudentId();
        this.firstName = student.getFirstName();
        this.lastName = student.getLastName();
        this.addressResponce=addressResponce1;

    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public AddressResponce getAddressResponce() {
        return addressResponce;
    }

    public void setAddressResponce(AddressResponce addressResponce) {
        this.addressResponce = addressResponce;
    }
}

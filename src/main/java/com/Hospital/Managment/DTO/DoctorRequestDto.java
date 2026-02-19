package com.Hospital.Managment.DTO;

public class DoctorRequestDto {


    private String name;
    private String field;
    private String email;
    private int salary;


    public DoctorRequestDto(String name, String field, String email, int salary) {
        this.name = name;
        this.field = field;
        this.email = email;
        this.salary = salary;
    }

    public DoctorRequestDto() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

}

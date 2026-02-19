package com.Hospital.Managment.DTO;

public class PatientRequestDto {

    private String name;
    private int age;
    private String disease;
    private String email;


    public PatientRequestDto(String name, int age, String disease, String email) {
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.email = email;
    }

    public PatientRequestDto() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}

package com.Hospital.Managment.Model;

public class Patient {

    private int id;
    private String name;
    private int age;
    private String disease;
    private String email;


    public Patient(String name, int age, String disease, String email) {
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.email = email;
    }

    public Patient() {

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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}

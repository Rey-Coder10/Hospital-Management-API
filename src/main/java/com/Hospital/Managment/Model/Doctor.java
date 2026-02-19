package com.Hospital.Managment.Model;

public class Doctor {


    private int id;
    private String name;
    private String field;
    private String email;
    private int salary;

    public Doctor() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public Doctor(String name, String field, String email, int salary) {
        this.name = name;
        this.field = field;
        this.email = email;
        this.salary = salary;
    }


}

package com.Hospital.Managment.DTO;

public class DoctorResponseDto {

    private int id;
    private String name;
    private String field;
    private String email;

    public DoctorResponseDto(String name, String field, String email) {
        this.name = name;
        this.field = field;
        this.email = email;
    }

    public DoctorResponseDto() {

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


}

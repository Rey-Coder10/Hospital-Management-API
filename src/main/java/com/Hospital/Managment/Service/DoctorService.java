package com.Hospital.Managment.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;

import com.Hospital.Managment.DTO.DoctorRequestDto;
import com.Hospital.Managment.DTO.DoctorResponseDto;
import com.Hospital.Managment.Model.Doctor;
import org.springframework.stereotype.Service;

@Service
public class DoctorService {

    List<Doctor> lisD = new ArrayList<>();
    int bill = 1;

    // Get all the doctor details

    public List<DoctorResponseDto> getD() {
        List<DoctorResponseDto> doc = new ArrayList<>();

        for (Doctor d : lisD) {
            DoctorResponseDto dt = new DoctorResponseDto();

            dt.setId(d.getId());
            dt.setName(d.getName());
            dt.setField(d.getField());
            dt.setEmail(d.getEmail());

            doc.add(dt);
        }
        return doc;
    }

    // Get doctor detail by their id

    public DoctorResponseDto getD2(int id) {
        DoctorResponseDto dt = new DoctorResponseDto();
        Doctor d = lisD.stream().filter(s -> s.getId() == id).findFirst().orElse(null);

        if (d == null) return null;

        dt.setId(d.getId());
        dt.setName(d.getName());
        dt.setField(d.getField());
        dt.setEmail(d.getEmail());

        return dt;
    }

    // Add doctor in the List provided
    public DoctorResponseDto addD(DoctorRequestDto dt) {
//        DoctorRequestDto->Doctor

        Doctor d = new Doctor();

        d.setName(dt.getName());
        d.setField(dt.getField());
        d.setEmail(dt.getEmail());
        d.setSalary(dt.getSalary());
        d.setId(bill++);

        //add to the list now
        lisD.add(d);


        //Doctor->DoctorResponseDto

        DoctorResponseDto dto = new DoctorResponseDto();

        dto.setId(d.getId());
        dto.setName(d.getName());
        dto.setField(d.getField());
        dto.setEmail(d.getEmail());
        return dto;
    }

    // Delete doctor by using id

    public String delDo(int id) {
        lisD.removeIf(s -> s.getId() == id);
        return "The doctor with an ID " + id + " has been removed";
    }

    // Partial update of doctors

    public DoctorResponseDto partialUpdate(int id, Map<String, Object> update) {
        for (Doctor d : lisD) {
            if (d.getId() == id) {
                if (update.containsKey("name"))
                    d.setName((String) update.get("name"));
                if (update.containsKey("field"))
                    d.setField((String) update.get("field"));
                if (update.containsKey("email"))
                    d.setEmail((String) update.get("email"));
                if (update.containsKey("salary"))
                    d.setSalary((int) update.get("salary"));


                //DoctorResponseDto->Doctor

                DoctorResponseDto dr = new DoctorResponseDto();

                dr.setName(d.getName());
                dr.setField(d.getField());
                dr.setEmail(d.getEmail());
                return dr;
            }
        }
        return null;
    }
}


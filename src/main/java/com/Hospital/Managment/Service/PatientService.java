package com.Hospital.Managment.Service;

import java.util.Map;
import java.util.List;
import java.util.ArrayList;

import com.Hospital.Managment.DTO.PatientRequestDto;
import com.Hospital.Managment.DTO.PatientResponseDto;
import com.Hospital.Managment.Model.Patient;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    List<Patient> pat = new ArrayList<>();

    int counter = 1;


    //Get all patient

    public List<PatientResponseDto> Getp() {
        List<PatientResponseDto> par = new ArrayList<>();

        for (Patient p : pat) {
            PatientResponseDto dt1 = new PatientResponseDto();

            dt1.setId(p.getId());
            dt1.setName(p.getName());
            dt1.setAge(p.getAge());
            dt1.setDisease(p.getDisease());

            par.add(dt1);
        }
        return par;
    }

    // Get patient by id

    public PatientResponseDto Getp2(int id) {
        Patient p = pat.stream().filter(s -> s.getId() == id).findFirst().orElse(null);

        if (p == null) return null;

        PatientResponseDto dt2 = new PatientResponseDto();

        dt2.setId(p.getId());
        dt2.setName(p.getName());
        dt2.setAge(p.getAge());
        dt2.setDisease(p.getDisease());
        return dt2;
    }

    //Add patient in the provided List

    public PatientResponseDto Addp(PatientRequestDto pdt) {

        //PatientRequestDto->Patient

        Patient p3 = new Patient();

        p3.setName(pdt.getName());
        p3.setAge(pdt.getAge());
        p3.setDisease(pdt.getDisease());
        p3.setEmail(pdt.getEmail());
        p3.setId(counter++);

        //Add it to the List
        pat.add(p3);


        //Patient->PatientResponseDto

        PatientResponseDto dt34 = new PatientResponseDto();

        dt34.setId(p3.getId());
        dt34.setName(p3.getName());
        dt34.setAge(p3.getAge());
        dt34.setDisease(p3.getDisease());

        return dt34;

    }

    // Delete a patient by their id

    public String Delp(int id) {
        pat.removeIf(s -> s.getId() == id);
        return "The patient with an id " + id + " has been removed";
    }

    //Partial update in case of Patient

    public PatientResponseDto partialU(int id, Map<String, Object> update) {
        for (Patient p : pat) {
            if (p.getId() == id) {
                if (update.containsKey("name"))
                    p.setName((String) update.get("name"));
                if (update.containsKey("age"))
                    p.setAge((int) update.get("age"));
                if (update.containsKey("disease"))
                    p.setDisease((String) update.get("disease"));
                PatientResponseDto dte = new PatientResponseDto();
                dte.setName(p.getName());
                dte.setAge(p.getAge());
                dte.setDisease(p.getDisease());
                return dte;
            }
        }
        return null;
    }


}

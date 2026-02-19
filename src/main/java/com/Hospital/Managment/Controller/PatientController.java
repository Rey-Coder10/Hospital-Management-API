package com.Hospital.Managment.Controller;

import java.util.List;
import java.util.Map;

import com.Hospital.Managment.DTO.PatientRequestDto;
import com.Hospital.Managment.DTO.PatientResponseDto;
import com.Hospital.Managment.Model.Patient;
import com.Hospital.Managment.Service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Hospital Management")
@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService pats;


    //Get all patients List
    @Operation(summary = "It will give the List of patients")
    @GetMapping
    public List<PatientResponseDto> getT() {
        return pats.Getp();
    }

    //Get the patients by their id

    @Operation(summary = "It will give the patient info by following its id")
    @GetMapping("/{id}")
    public PatientResponseDto getT2(@PathVariable int id) {
        return pats.Getp2(id);
    }

    //Add patient in the list
    @Operation(summary = "It will add the patient in the List")
    @PostMapping
    public PatientResponseDto addPa(@RequestBody PatientRequestDto pa) {
        return pats.Addp(pa);
    }

    //Delete the patient by their id
    @Operation(summary = "It will delete the patient info by following its id")
    @DeleteMapping("/{id}")
    public String delpa(@PathVariable int id) {
        return pats.Delp(id);
    }

    //Partial update
    @Operation(summary = "It will modify the patient info by its id")
    @PatchMapping("/{id}")
    public PatientResponseDto ParU(@PathVariable int id, @RequestBody Map<String, Object> update) {
        return pats.partialU(id, update);
    }

}

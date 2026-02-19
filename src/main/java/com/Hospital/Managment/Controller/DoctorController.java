package com.Hospital.Managment.Controller;

import java.util.List;
import java.util.Map;

import com.Hospital.Managment.DTO.DoctorRequestDto;
import com.Hospital.Managment.DTO.DoctorResponseDto;
import com.Hospital.Managment.Model.Doctor;
import com.Hospital.Managment.Service.DoctorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/doctors")
@Tag(name = "Hospital Management", description = "It gives information about Doctor API")
public class DoctorController {

    @Autowired
    private DoctorService docs;

    //Get all doctor details

    @Operation(summary = "It will show List of doctors present in the List")
    @GetMapping
    public List<DoctorResponseDto> Getdoc() {
        return docs.getD();
    }

    //Get doctor details by using id
    @Operation(summary = "It will give the doctor info by using its id")
    @GetMapping("/{id}")
    public DoctorResponseDto Getdoc2(@PathVariable int id) {
        return docs.getD2(id);
    }

    // Add doctor in the List provided

    @Operation(summary = "It will add the doctor in the List ")
    @PostMapping
    public DoctorResponseDto addDoct(@RequestBody DoctorRequestDto d) {
        return docs.addD(d);
    }

    //Delete a doctor by using its id
    @Operation(summary = "It will delete the doctor by following its id")
    @DeleteMapping("/{id}")
    public String Deldoc(@PathVariable int id) {
        return docs.delDo(id);

    }

    //Partial update for doctor
    @Operation(summary = "It will update the user by following its id")
    @PatchMapping("/{id}")
    public DoctorResponseDto partialU(@PathVariable int id, @RequestBody Map<String, Object> update) {
        return docs.partialUpdate(id, update);
    }
}

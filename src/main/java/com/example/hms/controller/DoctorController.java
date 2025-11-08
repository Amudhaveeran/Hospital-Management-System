package com.example.hms.controller;

import com.example.hms.models.Doctor;
import com.example.hms.service.seviceImplementation.DoctorServiceImplementation;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/doctor")
@AllArgsConstructor
public class DoctorController {

    private  final DoctorServiceImplementation doctorService;


    /* <<<<<POST>>>>>*/
    @PostMapping
    public Doctor addDoctor(Doctor doctor){
        return doctorService.addDoctor(doctor);
    }
    /* <<<<<GET>>>>>*/
    @GetMapping
    public List<Doctor> findAllDoctors(){
        return doctorService.findAllDoctors();
    }
    @GetMapping("/byId/{id}")
    public Doctor getDoctorById(@PathVariable Long id){
        return doctorService.getDoctorById(id);
    }
    /* <<<<<Delete>>>>>*/

    @DeleteMapping("/byId/{id}")
    public ResponseEntity<Doctor> deleteDoctor(@PathVariable Long id){
        return doctorService.deleteDoctor(id);
    }


    /* <<<<<POST>>>>>*/

    @PutMapping("/by/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id ,@RequestBody Doctor updatedDoctor){
        return doctorService.updateDoctor(id,updatedDoctor);
    }

    @PatchMapping("/by/{id}")
    public ResponseEntity<Doctor> updateDoctorSpecific(
            @PathVariable Long id,
            @RequestBody Map<String,Object> updatedDoctor
    ){
       return doctorService.updateDoctorSpecific(id,updatedDoctor);
    }


}

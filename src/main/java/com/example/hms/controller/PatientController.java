package com.example.hms.controller;

import com.example.hms.models.Patient;
import com.example.hms.service.seviceImplementation.PatientServiceImplementation;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/patients")
@AllArgsConstructor
public class PatientController {

    private final PatientServiceImplementation patientService;



    /* <<<<<<<<Post>>>>>>> */
    @PostMapping
    public Patient addPatient(@RequestBody Patient patient){

        return patientService.addPatient(patient);
    }

    /* <<<<<<<<Get>>>>>>> */

    // All patients
    @GetMapping
    public List<Patient> getAllPatients(){
        return patientService.getAllPatients();
    }

    // Patient  By Id
    @GetMapping("/byId/{id}")
    public  Patient  getPatientById( @PathVariable Long id){return  patientService.getPatientById(id);}


    /* <<<<<<<<Update>>>>>>> */
    @PutMapping("/byId/{id}")
    public ResponseEntity<Patient> updatePatient(
        @PathVariable Long id,
        @RequestBody Patient updatedPatient){

        return patientService.updatePatient(id,updatedPatient);
    }

    //Patient Update

    @PatchMapping("/byId/{id}")
    public ResponseEntity<Patient> updatePatientDetails(
            @PathVariable Long id,
            @RequestBody Map<String,Object> update
    )  {
        return patientService.updatePatientDetails(id,update);
    }

    /* <<<<<<<<Delete>>>>>>> */

    @DeleteMapping("/byId/{id}")
    public ResponseEntity<Object> deletePatientById(@PathVariable Long id){
         return patientService.deletePatientById(id);
    }


}

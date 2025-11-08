package com.example.hms.service.seviceImplementation;

import com.example.hms.models.Patient;
import com.example.hms.repository.PatientRepository;
import com.example.hms.service.serviceInterface.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
@Service
public class PatientServiceImplementation implements PatientService {
    @Autowired
    PatientRepository patientRepository;


    /* <<<<<<<<Post>>>>>>> */
    @Override
    public Patient addPatient(Patient patient){
        return patientRepository.save(patient);
    }



    /* <<<<<<<<Get>>>>>>> */

    // All patients
    @Override
    public List<Patient> getAllPatients(){
        return patientRepository.findAll();
    }

    // Patient  By Id
    @Override
    public  Patient  getPatientById(Long id){
        return  patientRepository.findById(id).
                orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Patient Not Found !"));
    }


    /* <<<<<<<<Delete>>>>>>> */
    @Override
    public ResponseEntity<Patient> updatePatient(
          Long id,
          Patient updatedPatient){

        return patientRepository.findById(id).map(
                (patient)->{
                    patient.setName(updatedPatient.getName());
                    patient.setDob(updatedPatient.getDob());
                    patient.setGender(updatedPatient.getGender());
                    patientRepository.save(patient);
                    return ResponseEntity.ok(patient);
                }
        ).orElseGet(()->ResponseEntity.notFound().build());
    }

    //PartialUpdate

    @Override
    public ResponseEntity<Patient> updatePatientDetails(
           Long id,
           Map<String,Object> update
    )  {
        return patientRepository.findById(id)
                .map(
                        (patient -> {
                            if(update.containsKey("name")){
                                patient.setName((String) update.get("name"));
                            }
                            if(update.containsKey("gender")){
                                patient.setGender((String) update.get("gender"));
                            }
                            if(update.containsKey("dob")){
                                patient.setDob((LocalDate) update.get("dob"));
                            }
                            patientRepository.save(patient);
                            return ResponseEntity.ok(patient);
                        })
                ).orElseGet(()->ResponseEntity.notFound().build());
    }







    /* <<<<<<<<Delete>>>>>>> */

    @Override
    public ResponseEntity<Object> deletePatientById(Long id){
        return patientRepository.findById(id).map(
                        (patient)->{
                            patientRepository.delete(patient);
                            return ResponseEntity.noContent().build(); // HTTP 204
                        })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


}

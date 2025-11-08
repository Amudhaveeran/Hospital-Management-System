package com.example.hms.service.serviceInterface;

import com.example.hms.models.Patient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface PatientService {
    Patient addPatient(Patient patient);
    List<Patient> getAllPatients();
    Patient  getPatientById(Long id);
    ResponseEntity<Patient> updatePatient(
            Long id,
            Patient updatedPatient);

    ResponseEntity<Patient> updatePatientDetails(
            Long id,
            Map<String, Object> update
    )  ;

    ResponseEntity<Object> deletePatientById(Long id);


}

package com.example.hms.service.seviceImplementation;

import com.example.hms.models.Doctor;
import com.example.hms.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
@Service
public class DoctorServiceImplementation {
    @Autowired
    public DoctorRepository doctorRepository;

    /* <<<<<POST>>>>>*/

    public Doctor addDoctor(Doctor doctor){
        return doctorRepository.save(doctor);
    }
    /* <<<<<GET>>>>>*/

    public List<Doctor> findAllDoctors(){
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Long id){
        return doctorRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"DoctorNotFound"));
    }
    /* <<<<<Delete>>>>>*/


    public ResponseEntity<Doctor> deleteDoctor(Long id){
        return doctorRepository.findById(id).map(
                (doctor)->{
                    doctorRepository.delete(doctor);
                    return ResponseEntity.ok(doctor);
                }
        ).orElseGet(()->ResponseEntity.notFound().build());
    }


    /* <<<<<POST>>>>>*/


    public ResponseEntity<Doctor> updateDoctor(Long id , Doctor updatedDoctor){
        return doctorRepository.findById(id).map(
                (doctor -> {
                    doctor.setDob(updatedDoctor.getDob());
                    doctor.setName((updatedDoctor.getName()));
                    doctor.setGender(updatedDoctor.getGender());
                    doctor.setSalary(updatedDoctor.getSalary());
                    doctor.setSpeciality(updatedDoctor.getSpeciality());
                    doctorRepository.save(doctor);
                    return ResponseEntity.ok(doctor);
                })
        ).orElseGet(()->ResponseEntity.notFound().build());
    }


    public ResponseEntity<Doctor> updateDoctorSpecific(
           Long id,
           Map<String,Object> updatedDoctor
    ){
        return doctorRepository.findById(id).map(
                (doctor -> {
                    if(updatedDoctor.containsKey("name")){
                        doctor.setName((String)updatedDoctor.get("name"));
                    }
                    if(updatedDoctor.containsKey("dob")){
                        doctor.setDob((LocalDateTime) updatedDoctor.get("dob"));
                    }
                    if(updatedDoctor.containsKey("gender")){
                        doctor.setGender((String)updatedDoctor.get("gender"));
                    }
                    if(updatedDoctor.containsKey("salary")){
                        doctor.setSalary((Double) updatedDoctor.get("salary"));
                    }
                    if(updatedDoctor.containsKey("speciality")){
                        doctor.setSpeciality((String) updatedDoctor.get("salary"));
                    }
                    doctorRepository.save(doctor);
                    return ResponseEntity.ok(doctor);

                })
        ).orElseGet(()->ResponseEntity.notFound().build());
    }

}

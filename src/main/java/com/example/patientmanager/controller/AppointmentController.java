package com.example.patientmanager.controller;


import com.example.patientmanager.entity.Appointment;
import com.example.patientmanager.entity.Patient;
import com.example.patientmanager.repository.AppointmentRepository;
import com.example.patientmanager.repository.PatientRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentRepository appointmentRepository;

    private final PatientRepository patientRepository;

    public AppointmentController(AppointmentRepository appointmentRepository, PatientRepository patientRepository){
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
    }

    @GetMapping
    public List<Appointment> getAllAppointments(){
        return appointmentRepository.findAll();
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment){

        //check patient in DB
        Long patientId = appointment.getPatient().getId();
       Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient Not Found"));
        appointment.setPatient(patient);
       return appointmentRepository.save(appointment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable Long id, @RequestBody Appointment updateAppointment){

        Appointment foundAppointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));

        foundAppointment.setDateTime(updateAppointment.getDateTime());
        foundAppointment.setDescription(updateAppointment.getDescription());

        if(updateAppointment.getPatient() != null){
            Long patientId = updateAppointment.getPatient().getId();
            Patient patient = patientRepository.findById(patientId)
                    .orElseThrow(() -> new RuntimeException("Patient not found"));
            foundAppointment.setPatient(patient);
        }
        return ResponseEntity.ok(appointmentRepository.save(foundAppointment));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        return appointmentRepository.findById(id)
                .map(appointment -> {
                    appointmentRepository.delete(appointment);
                    return  ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

}

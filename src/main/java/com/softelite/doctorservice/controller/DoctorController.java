package com.softelite.doctorservice.controller;

import com.softelite.doctorservice.model.Doctor;
import com.softelite.doctorservice.model.DoctorSlot;
import com.softelite.doctorservice.service.DoctorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public List<Doctor> getDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Integer id) {
        Doctor doctor = doctorService.getDoctorById(id);

        if (doctor == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(doctor);
    }

    // Search doctors by specialty
    // Example: /api/doctors/search?specialty=Cardiology
    @GetMapping("/search")
    public ResponseEntity<List<Doctor>> searchDoctorsBySpecialty(
            @RequestParam String specialty) {

        List<Doctor> doctors = doctorService.searchDoctorsBySpecialty(specialty);

        if (doctors.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(doctors);
    }

    // Get open slots by doctor ID
    // Example: /api/doctors/1/slots/open
    @GetMapping("/{id}/slots/open")
    public ResponseEntity<List<DoctorSlot>> getOpenSlotsByDoctorId(
            @PathVariable Integer id) {

        List<DoctorSlot> slots = doctorService.getOpenSlotsByDoctorId(id);

        if (slots.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(slots);
    }

    // Search open slots by specialty
    // Example: /api/doctors/slots/search?specialty=Cardiology
    @GetMapping("/slots/search")
    public ResponseEntity<List<DoctorSlot>> searchOpenSlotsBySpecialty(
            @RequestParam String specialty) {

        List<DoctorSlot> slots = doctorService.searchOpenSlotsBySpecialty(specialty);

        if (slots.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(slots);
    }

    // Book slot
    // Example: /api/doctors/slots/2/book
    @PostMapping("/slots/{slotId}/book")
    public ResponseEntity<String> bookSlot(@PathVariable Integer slotId) {
        boolean booked = doctorService.bookSlot(slotId);

        if (!booked) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Slot already booked or not found");
        }

        return ResponseEntity.ok("Slot booked successfully");
    }

    @PostMapping("/slots/book-by-specialty")
    public ResponseEntity<String> bookSlotBySpecialty(@RequestParam String specialty) {
        boolean booked = doctorService.bookSlotBySpecialty(specialty);

        if (!booked) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("No open slot available for specialty: " + specialty);
        }

        return ResponseEntity.ok("Slot booked successfully for specialty: " + specialty);
    }
}

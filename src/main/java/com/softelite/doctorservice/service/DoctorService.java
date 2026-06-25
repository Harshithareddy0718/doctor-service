package com.softelite.doctorservice.service;

import com.softelite.doctorservice.mapper.DoctorMapper;
import com.softelite.doctorservice.model.Doctor;
import com.softelite.doctorservice.model.DoctorSlot;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorMapper doctorMapper;

    public DoctorService(DoctorMapper doctorMapper) {
        this.doctorMapper = doctorMapper;
    }

    public List<Doctor> getAllDoctors() {
        return doctorMapper.findAll();
    }

    public Doctor getDoctorById(Integer id) {
        return doctorMapper.findDoctorById(id);
    }

    public List<Doctor> searchDoctorsBySpecialty(String specialty) {
        return doctorMapper.findBySpecialty(specialty);
    }

    public List<DoctorSlot> getOpenSlotsByDoctorId(Integer doctorId) {
        return doctorMapper.findOpenSlotsByDoctorId(doctorId);
    }

    public List<DoctorSlot> searchOpenSlotsBySpecialty(String specialty) {
        return doctorMapper.findOpenSlotsBySpecialty(specialty);
    }

    public boolean bookSlot(Integer slotId) {
        int rowsUpdated = doctorMapper.bookSlot(slotId);
        return rowsUpdated == 1;
    }
    public boolean bookSlotBySpecialty(String specialty) {
        int rowsUpdated = doctorMapper.bookSlotBySpecialty(specialty);
        return rowsUpdated == 1;
    }
}
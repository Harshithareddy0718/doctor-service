package com.softelite.doctorservice.mapper;

import com.softelite.doctorservice.model.Doctor;
import com.softelite.doctorservice.model.DoctorSlot;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


import java.util.List;

@Mapper
public interface DoctorMapper {

    List<Doctor> findAll();

    Doctor findDoctorById(@Param("id") Integer id);

    List<Doctor> findBySpecialty(@Param("specialty") String specialty);

    List<DoctorSlot> findOpenSlotsByDoctorId(@Param("doctorId") Integer doctorId);

    List<DoctorSlot> findOpenSlotsBySpecialty(@Param("specialty") String specialty);

    int bookSlot(@Param("slotId") Integer slotId);
    int bookSlotBySpecialty(@Param("specialty") String specialty);
}
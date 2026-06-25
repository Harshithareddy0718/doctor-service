package com.softelite.doctorservice.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class DoctorSlot {
    private Integer id;
    private Integer doctorId;
    private LocalDateTime slotTime;
    private Boolean booked;
}

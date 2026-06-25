package com.softelite.doctorservice.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Doctor {
    private Integer id;
    private String name;
    private String specialty;
}

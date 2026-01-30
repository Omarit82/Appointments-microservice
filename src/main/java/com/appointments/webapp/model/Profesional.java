package com.appointments.webapp.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Profesional extends Person {
    private String license;
    private String speciality;
    private List<Appointment> appointments = new ArrayList<>();

    public Profesional() {
    }

    public Profesional(String license, String speciality) {
        this.license = license;
        this.speciality = speciality;
    }
}

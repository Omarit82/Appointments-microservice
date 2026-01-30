package com.appointments.webapp.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Appointment {
    private LocalDate dateOfAppointment;
    private User user;
    private Profesional prof;

    public Appointment() {

    }

    public Appointment(LocalDate dateOfAppointment, User user, Profesional prof) {
        this.dateOfAppointment = dateOfAppointment;
        this.user = user;
        this.prof = prof;
    }
}

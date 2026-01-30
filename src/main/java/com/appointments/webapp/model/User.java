package com.appointments.webapp.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class User extends Person {
    private List<Appointment> appointments = new ArrayList<>();
    private String address;

    public User() {

    }

}

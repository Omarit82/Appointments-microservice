package com.appointments.webapp.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Person {
    private String id;
    private String name;
    private String lastName;
    private Long telephone;

    public Person() {
    }

    public Person(String id, String name, String lastName, Long telephone) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.telephone = telephone;
    }
}

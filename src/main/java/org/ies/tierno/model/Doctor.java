package org.ies.tierno.model;

import lombok.Data;

import java.util.List;

@Data
public class Doctor extends Person {
    private String id;
    private String speciality;
    List<Appointment> schedule;

    public Doctor(String nif, String name, String surname, int age, String id, String speciality, List<Appointment> schedule) {
        super(nif, name, surname, age);
        this.id = id;
        this.speciality = speciality;
        this.schedule = schedule;
    }
}

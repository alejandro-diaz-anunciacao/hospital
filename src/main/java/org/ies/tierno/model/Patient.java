package org.ies.tierno.model;

import lombok.Data;

import java.util.List;

@Data
public class Patient extends Person{
    private List<String> medicalHistory;
    private int phoneNumber;

    public Patient(String nif, String name, String surname, int age, List<String> medicalHistory, int phoneNumber) {
        super(nif, name, surname, age);
        this.medicalHistory = medicalHistory;
        this.phoneNumber = phoneNumber;
    }
}

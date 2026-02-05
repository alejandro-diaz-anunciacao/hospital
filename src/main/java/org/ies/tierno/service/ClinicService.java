package org.ies.tierno.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.ies.tierno.model.Doctor;
import org.ies.tierno.model.Patient;

import java.util.List;

@Data
@AllArgsConstructor
public class ClinicService {
    private List<Patient> registeredPatients;
    private List<Doctor> medicalStaff;

    public List<Patient> patientDischarge() {

    }
}

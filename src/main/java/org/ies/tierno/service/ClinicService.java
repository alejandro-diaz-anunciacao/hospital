package org.ies.tierno.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.ies.tierno.model.Appointment;
import org.ies.tierno.model.Doctor;
import org.ies.tierno.model.Patient;
import org.ies.tierno.reader.scanner.ScannerDoctorReader;
import org.ies.tierno.reader.scanner.ScannerPatientReader;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class ClinicService {
    private List<Patient> registeredPatients;
    private List<Doctor> medicalStaff;
    private List<Appointment> appointmentsList;
    private ScannerPatientReader scannerPatientReader;
    private ScannerDoctorReader scannerDoctorReader;

    public void patientDischarge() {
        Patient newPatient = scannerPatientReader.read();
        Patient patientSearcher = searchPatient(newPatient.getNif());

        if (patientSearcher == null) {
            registeredPatients.add(newPatient);
            System.out.println("Paciente registrado con éxito");
        } else {
            System.out.println("ERROR: El paciente ya está registrado");
        }
    }

    public void doctorDischarge() {
        Doctor newDoctor = scannerDoctorReader.read();
        Doctor doctorSearcher = searchDoctor(newDoctor.getNif());

        if (doctorSearcher == null) {
            medicalStaff.add(newDoctor);
            System.out.println("Médico registrado con éxito");
        } else {
            System.out.println("ERROR: El paciente ya está registado");
        }
    }

    public Patient searchPatient(String nifPatient) {
        for (Patient patient: registeredPatients) {
            if (patient.getNif().equals(nifPatient)) {
                return patient;
            }
        }
        return null;
    }

    public Doctor searchDoctor(String nifDoctor) {
        for (Doctor doctor: medicalStaff) {
            if (doctor.getNif().equals(nifDoctor)) {
                return doctor;
            }
        }
        return null;
    }

    public void createAppointment(String nifPatient, String idDoctor, LocalDateTime date) {
        Patient patient = searchPatient(nifPatient);
        if (patient != null) {
            Doctor doctor = searchDoctor(idDoctor);
            if (doctor != null) {
                for (doctor.getSchedule())
            }
        }
    }
}

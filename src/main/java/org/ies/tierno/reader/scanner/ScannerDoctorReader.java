package org.ies.tierno.reader.scanner;

import org.ies.tierno.model.Appointment;
import org.ies.tierno.model.Doctor;
import org.ies.tierno.reader.PersonReader;
import org.ies.tierno.reader.Reader;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ScannerDoctorReader extends PersonReader implements Reader<Doctor> {

    public ScannerDoctorReader(Scanner scanner) {
        super(scanner);
    }

    @Override
    public Doctor read() {
        System.out.println("----- Introduce los datos del médico -----");

        String nif = setNif();
        String name = setName();
        String surname = setSurname();
        int age = setAge();

        String id = scanner.nextLine();
        String speciality = scanner.nextLine();
        List<Appointment> schedule = new ArrayList<>();

        return new Doctor(nif, name, surname, age, id, speciality, schedule);
    }
}

package org.ies.tierno.reader.scanner;

import lombok.AllArgsConstructor;
import org.ies.tierno.model.Patient;
import org.ies.tierno.reader.Reader;
import org.ies.tierno.reader.PersonReader;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ScannerPatientReader extends PersonReader implements Reader<Patient> {

    public ScannerPatientReader(Scanner scanner) {
        super(scanner);
    }

    @Override
    public Patient read() {
        System.out.println("----- Introduce los datos del paciente -----");

        String nif = setNif();
        String name = setName();
        String surname = setSurname();
        int age = setAge();

        List<String> medicalHistory = new ArrayList<>();

        int phoneNumber = scanner.nextInt();
        scanner.nextLine();

        return new Patient(nif, name, surname, age, medicalHistory, phoneNumber);
    }
}

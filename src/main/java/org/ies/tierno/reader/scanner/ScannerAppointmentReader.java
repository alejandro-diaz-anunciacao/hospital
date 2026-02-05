package org.ies.tierno.reader.scanner;

import lombok.AllArgsConstructor;
import org.ies.tierno.model.Appointment;
import org.ies.tierno.reader.Reader;

import java.time.LocalDateTime;
import java.util.Scanner;

@AllArgsConstructor
public class ScannerAppointmentReader implements Reader<Appointment> {
    private final Scanner scanner;

    @Override
    public Appointment read() {
        System.out.println("----- Introduce los datos de la cita -----");
        String id = scanner.nextLine();

        System.out.println("Introduce la fecha de la cita");

        System.out.println("Día: ");
        int day = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Mes (numero): ");
        int month = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Año: ");
        int year = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Hora: ");
        int hour = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Minuto: ");
        int minute = scanner.nextInt();
        scanner.nextLine();

        LocalDateTime date = LocalDateTime.of(year, month, day, hour, minute);

    }
}

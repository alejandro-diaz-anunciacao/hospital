package org.ies.tierno.reader;

import lombok.AllArgsConstructor;

import java.util.Scanner;

@AllArgsConstructor
public abstract class PersonReader {
    protected final Scanner scanner;

    protected String setNif() {
        System.out.print("NIF: ");
        String nif = scanner.nextLine();
        return nif;
    }

    protected String setName() {
        System.out.print("Nombre: ");
        String name = scanner.nextLine();
        return name;
    }

    protected String setSurname() {
        System.out.print("Apellido: ");
        String surname = scanner.nextLine();
        return surname;
    }

    protected int setAge() {
        System.out.print("Edad: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        return age;
    }
}

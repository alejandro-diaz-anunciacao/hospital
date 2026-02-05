package org.ies.tierno.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public abstract class Person {
    protected String nif;
    protected String name;
    protected String surname;
    protected int age;
}

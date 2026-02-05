package org.ies.tierno.model;

import java.time.LocalDateTime;

public class Appointment {
    private String id;
    private LocalDateTime date;
    private Doctor doctor;
    private String reason;
    private boolean performed;
}

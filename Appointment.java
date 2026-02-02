package model;

import java.time.LocalDate;

public class Appointment {

    // ----------------------------
    // FIELDS (ENCAPSULATED)
    // ----------------------------
    private final int id;
    private final Client client;                 // COMPOSITION (HAS-A)
    private final LocalDate date;
    private final AppointmentType type;
    private AppointmentStatus status;
    private String notes;

    // ----------------------------
    // CONSTRUCTOR + VALIDATION
    // ----------------------------
    public Appointment(
            int id,
            Client client,
            LocalDate date,
            AppointmentType type,
            String notes
    ) {
        if (id <= 0) {
            throw new IllegalArgumentException("Appointment id must be positive");
        }
        if (client == null) {
            throw new IllegalArgumentException("Client is required");
        }
        if (date == null) {
            throw new IllegalArgumentException("Date is required");
        }
        if (type == null) {
            throw new IllegalArgumentException("Appointment type is required");
        }

        this.id = id;
        this.client = client;
        this.date = date;
        this.type = type;
        this.notes = notes;
        this.status = AppointmentStatus.SCHEDULED; // default state
    }

    // ----------------------------
    // GETTERS
    // ----------------------------
    public int getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public LocalDate getDate() {
        return date;
    }

    public AppointmentType getType() {
        return type;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public String getNotes() {
        return notes;
    }

    // ----------------------------
    // BUSINESS METHODS
    // ----------------------------
    public void markCompleted() {
        this.status = AppointmentStatus.COMPLETED;
    }

    public void cancel() {
        this.status = AppointmentStatus.CANCELED;
    }

    public String getSummary() {
        return "Appointment #" + id +
                " | " + client.getSummary() +
                " | " + date +
                " | " + type +
                " | " + status;
    }
}

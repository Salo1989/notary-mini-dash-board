package service;

import model.Appointment;
import model.AppointmentType;
import model.Client;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class NotaryOffice {

    // ----------------------------
    // COLLECTIONS (ENCAPSULATED)
    // ----------------------------
    private final Map<String, Client> clientsById;
    private final ArrayList<Appointment> appointments;
    private int nextAppointmentId;

    // ----------------------------
    // CONSTRUCTOR
    // ----------------------------
    public NotaryOffice() {
        this.clientsById = new HashMap<>();
        this.appointments = new ArrayList<>();
        this.nextAppointmentId = 1;
    }

    // ----------------------------
    // CLIENT MANAGEMENT
    // ----------------------------
    public void addClient(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }
        clientsById.put(client.getId(), client);
    }

    public Client getClientById(String id) {
        return clientsById.get(id);
    }

    public ArrayList<Client> getAllClients() {
        return new ArrayList<>(clientsById.values());
    }

    // ----------------------------
    // APPOINTMENT MANAGEMENT
    // ----------------------------
    public Appointment createAppointment(
            Client client,
            LocalDate date,
            AppointmentType type,
            String notes
    ) {
        Appointment appointment = new Appointment(
                nextAppointmentId++,
                client,
                date,
                type,
                notes
        );

        appointments.add(appointment);
        return appointment;
    }

    public ArrayList<Appointment> getAllAppointments() {
        return new ArrayList<>(appointments);
    }

    public ArrayList<Appointment> getAppointmentsForClient(String clientId) {
        ArrayList<Appointment> result = new ArrayList<>();

        for (Appointment a : appointments) {
            if (a.getClient().getId().equals(clientId)) {
                result.add(a);
            }
        }

        return result;
    }
}

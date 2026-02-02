import model.*;
import service.*;
import api.NotaryApi;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        NotaryApi.start();
        System.out.println("=== Notary Office App Starting ===");

        // -----------------------------------------
        // STEP 1: Create service layer
        // Concept: Composition + Service abstraction
        // -----------------------------------------
        NotaryOffice office = new NotaryOffice();

        // -----------------------------------------
        // STEP 2: Create clients
        // Concept: Encapsulation + Constructor validation
        // -----------------------------------------
        Client c1 = new Client(
                "C-100",
                "David Cohen",
                "050-123-4567",
                "david@email.com"
        );

        Client c2 = new Client(
                "C-101",
                "Sarah Levi",
                "050-987-6543",
                "sarah@email.com"
        );

        office.addClient(c1);
        office.addClient(c2);

        // -----------------------------------------
        // STEP 3: Create appointments
        // Concept: Composition + Enum usage
        // -----------------------------------------
        Appointment a1 = office.createAppointment(
                c1,
                LocalDate.now(),
                AppointmentType.GENERAL_NOTARY,
                "Power of attorney"
        );

        Appointment a2 = office.createAppointment(
                c2,
                LocalDate.now().plusDays(1),
                AppointmentType.LOAN_SIGNING,
                "Mortgage documents"
        );

        // -----------------------------------------
        // STEP 4: Polymorphism (interface usage)
        // Concept: Interface + dynamic behavior
        // -----------------------------------------
        PaymentProcessor payment;

        payment = new CashPayment();
        payment.processPayment(150.0);

        payment = new CardPayment("4321");
        payment.processPayment(350.0);

        // -----------------------------------------
        // STEP 5: Business actions
        // Concept: Domain behavior
        // -----------------------------------------
        a1.markCompleted();

        // -----------------------------------------
        // STEP 6: Print current state
        // Concept: Read-only accessors
        // -----------------------------------------
        System.out.println("\nAppointments:");
        for (Appointment a : office.getAllAppointments()) {
            System.out.println(a.getSummary());
        }

        // -----------------------------------------
        // STEP 7: Start background reminder thread
        // Concept: Multithreading + Runnable
        // -----------------------------------------
        ReminderTask reminderTask =
                new ReminderTask(office.getAllAppointments());

        Thread reminderThread = new Thread(reminderTask);
        reminderThread.start();

        // -----------------------------------------
        // STEP 8: Exception handling example
        // Concept: Defensive programming
        // -----------------------------------------
        try {
            office.addClient(null); // force an error
        } catch (IllegalArgumentException e) {
            System.out.println("Handled error: " + e.getMessage());
        }

        System.out.println("=== Notary Office App Finished ===");

    }

}

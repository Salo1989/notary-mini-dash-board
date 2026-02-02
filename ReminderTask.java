package service;

import model.Appointment;

import java.time.LocalDate;
import java.util.List;

public class ReminderTask implements Runnable {

    private final List<Appointment> appointments;

    public ReminderTask(List<Appointment> appointments) {
        this.appointments = appointments;
    }

    @Override
    public void run() {
        System.out.println("🔔 Reminder service started...");

        for (Appointment a : appointments) {
            if (a.getDate().equals(LocalDate.now())
                    && a.getStatus().name().equals("SCHEDULED")) {

                System.out.println(
                        "Reminder: Appointment today for "
                                + a.getClient().getFullName()
                );
            }
        }
    }
}

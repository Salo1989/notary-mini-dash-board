package api;

import com.google.gson.Gson;
import model.Appointment;
import model.AppointmentType;
import model.Client;
import service.NotaryOffice;

import java.time.LocalDate;
import java.util.UUID;

import static spark.Spark.*;

public class NotaryApi {

    private static final NotaryOffice office = new NotaryOffice();
    private static final Gson gson = new Gson();

    public static void start() {

        port(4567);

        // Serve frontend
        staticFiles.externalLocation("src/resources/public");

        enableCORS();

        // ------------------------
        // SAMPLE DATA
        // ------------------------
        Client c1 = new Client(
                "C-1",
                "David Cohen",
                "050-123-4567",
                "david@email.com"
        );
        office.addClient(c1);

        office.createAppointment(
                c1,
                LocalDate.now(),
                AppointmentType.GENERAL_NOTARY,
                "Power of attorney"
        );

        // ------------------------
        // CLIENTS API
        // ------------------------
        get("/clients", (req, res) -> {
            res.type("application/json");
            return gson.toJson(office.getAllClients());
        });

        post("/clients", (req, res) -> {
            res.type("application/json");

            Client body = gson.fromJson(req.body(), Client.class);

            if (body.getId() == null || body.getId().isEmpty()) {
                body.setId(UUID.randomUUID().toString());
            }

            office.addClient(body);
            return gson.toJson(body);
        });

        // ------------------------
        // APPOINTMENTS API
        // ------------------------
        get("/appointments", (req, res) -> {
            res.type("application/json");
            return gson.toJson(office.getAllAppointments());
        });

        post("/appointments", (req, res) -> {
            res.type("application/json");

            AppointmentRequest body =
                    gson.fromJson(req.body(), AppointmentRequest.class);

            Client client = office.getClientById(body.clientId);
            if (client == null) {
                res.status(400);
                return "Invalid client";
            }

            Appointment appt = office.createAppointment(
                    client,
                    LocalDate.parse(body.date),
                    AppointmentType.valueOf(body.type),
                    body.notes
            );

            return gson.toJson(appt);
        });
    }

    // ------------------------
    // REQUEST DTO
    // ------------------------
    private static class AppointmentRequest {
        String clientId;
        String date;
        String type;
        String notes;
    }

    // ------------------------
    // CORS
    // ------------------------
    private static void enableCORS() {
        options("/*", (request, response) -> {
            String headers = request.headers("Access-Control-Request-Headers");
            if (headers != null) {
                response.header("Access-Control-Allow-Headers", headers);
            }

            String method = request.headers("Access-Control-Request-Method");
            if (method != null) {
                response.header("Access-Control-Allow-Methods", method);
            }
            return "OK";
        });

        before((request, response) -> {
            response.header("Access-Control-Allow-Origin", "*");
            response.header("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
            response.header("Access-Control-Allow-Headers", "Content-Type,Authorization");
        });
    }
}

package model;

public class Client {

    // ----------------------------
    // ENCAPSULATED FIELDS
    // ----------------------------
    private String id;
    private String fullName;
    private String phone;
    private String email;

    // ----------------------------
    // CONSTRUCTOR + VALIDATION
    // ----------------------------
    public Client(String id, String fullName, String phone, String email) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Client id cannot be empty");
        }
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name is required");
        }
        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Phone number is required");
        }

        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
    }

    // ----------------------------
    // GETTERS (NO SETTER FOR ID)
    // ----------------------------
    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    // ----------------------------
    // SETTERS (CONTROLLED)
    // ----------------------------
    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name cannot be empty");
        }
        this.fullName = fullName;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Phone cannot be empty");
        }
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // ----------------------------
    // DOMAIN BEHAVIOR
    // ----------------------------
    public String getSummary() {
        return fullName + " | " + phone;
    }

    public void setId(String id) {
        this.id = id;
    }
}

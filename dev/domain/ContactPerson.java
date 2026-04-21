package domain;

/**
 * Represents a contact person for a supplier.
 * Matches the Domain Layer definition in the Class Diagram.
 */
public class ContactPerson {
    private String name;
    private String email;
    private String phone;

    public ContactPerson(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}
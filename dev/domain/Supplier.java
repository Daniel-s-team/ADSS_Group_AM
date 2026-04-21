package domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Supplier in the system.
 * Matches the Domain Layer definition in the Class Diagram.
 */
public class Supplier {
    private int companyId;
    private String name;
    private String bankAccount;
    private String paymentTerms;
    
    // Multiplicity 1 -> * with ContactPerson
    private List<ContactPerson> contacts;
    
    // Multiplicity 1 -> 1 with Agreement
    private Agreement agreement;

    public Supplier(int companyId, String name, String bankAccount, String paymentTerms) {
        this.companyId = companyId;
        this.name = name;
        this.bankAccount = bankAccount;
        this.paymentTerms = paymentTerms;
        this.contacts = new ArrayList<>();
    }

    // Getters
    public int getCompanyId() { return companyId; }
    public String getName() { return name; }
    public String getBankAccount() { return bankAccount; }
    public String getPaymentTerms() { return paymentTerms; }
    
    // Setters & Relations
    public void setAgreement(Agreement agreement) {
        this.agreement = agreement;
    }

    public Agreement getAgreement() {
        return agreement;
    }

    public void addContact(ContactPerson contact) {
        this.contacts.add(contact);
    }

    public List<ContactPerson> getContacts() {
        return contacts;
    }
}
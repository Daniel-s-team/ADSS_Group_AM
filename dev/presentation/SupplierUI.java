package presentation;

import domain.*;
import java.util.Scanner;

/**
 * Presentation Layer: Handles user interaction via CLI.
 * Matches the SupplierUI definition in the Class Diagram.
 */
public class SupplierUI {
    private static SupplierController controller = new SupplierController();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Requirement: System must load with demo data
        loadInitialData();
        
        boolean running = true;
        while (running) {
            System.out.println("\n--- Super-Li Supplier System ---");
            System.out.println("1. List Suppliers");
            System.out.println("2. Calculate Item Price (with Discounts)");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    displaySuppliers();
                    break;
                case "2":
                    calculatePrice();
                    break;
                case "3":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void loadInitialData() {
        // Initializing data outside the domain layer as requested
        Supplier tnuva = new Supplier(511234567, "Tnuva", "Bank Leumi 10-123", "Net+30");
        tnuva.addContact(new ContactPerson("Yossi", "yossi@tnuva.co.il", "050-1234567"));
        
        Agreement agreement = new Agreement(Agreement.DeliveryType.FIXED_DAYS);
        agreement.addDay("Sunday");
        
        // Adding item: Milk with 5% discount for 100+ units
        AgreementItem milk = new AgreementItem(1, "CAT-MILK", 5.90);
        milk.addDiscount(100, 5.0);
        
        agreement.addItem(milk);
        tnuva.setAgreement(agreement);
        controller.addSupplier(tnuva);
        
        System.out.println("System initialized with demo data.");
    }

    private static void displaySuppliers() {
        System.out.println("\nRegistered Suppliers:");
        for (Supplier s : controller.getAllSuppliers()) {
            System.out.println("ID: " + s.getCompanyId() + " | Name: " + s.getName());
        }
    }

    private static void calculatePrice() {
        System.out.print("Enter Supplier ID: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Supplier s = controller.getSupplierById(id);
            if (s == null) {
                System.out.println("Supplier not found.");
                return;
            }

            System.out.println("Items for " + s.getName() + ":");
            for (AgreementItem item : s.getAgreement().getItems().values()) {
                System.out.print("Item " + item.getItemId() + " (Base: " + item.getBasePrice() + "). Enter Quantity: ");
                int qty = Integer.parseInt(scanner.nextLine());
                System.out.println("Final Price per unit: " + item.calculateFinalPrice(qty));
            }
        } catch (Exception e) {
            System.out.println("Error: Invalid input.");
        }
    }
}
package domain;

/**
 * Unit Tests for the Supplier Module.
 * Requirement: At least 10 tests.
 */
public class SupplierTests {

    public static void main(String[] args) {
        runTests();
    }

    public static void runTests() {
        int passed = 0;
        int failed = 0;

        System.out.println("Starting 10 Unit Tests...");

        // Test 1: Calculate price with NO discount
        if (testNoDiscount()) passed++; else failed++;

        // Test 2: Calculate price WITH 5% discount (Boundary - exactly 100)
        if (testExactDiscountBoundary()) passed++; else failed++;

        // Test 3: Calculate price WITH 5% discount (Above 100)
        if (testAboveDiscountBoundary()) passed++; else failed++;

        // Test 4: Highest discount selection (Multiple rules)
        if (testMultipleDiscountRules()) passed++; else failed++;

        // Test 5: Supplier creation and data integrity
        if (testSupplierCreation()) passed++; else failed++;

        // Test 6: Adding contact person to supplier
        if (testAddContact()) passed++; else failed++;

        // Test 7: Agreement delivery type integrity
        if (testAgreementDeliveryType()) passed++; else failed++;

        // Test 8: Price with zero quantity (Edge case)
        if (testZeroQuantity()) passed++; else failed++;

        // Test 9: Item lookup in agreement
        if (testItemLookup()) passed++; else failed++;

        // Test 10: Discount rule values integrity
        if (testDiscountRuleIntegrity()) passed++; else failed++;

        System.out.println("\nTest Summary:");
        System.out.println("Passed: " + passed + "/10");
        System.out.println("Failed: " + failed + "/10");
    }

    private static boolean testNoDiscount() {
        AgreementItem item = new AgreementItem(1, "A1", 10.0);
        item.addDiscount(100, 5.0);
        return item.calculateFinalPrice(50) == 10.0;
    }

    private static boolean testExactDiscountBoundary() {
        AgreementItem item = new AgreementItem(1, "A1", 10.0);
        item.addDiscount(100, 10.0);
        return item.calculateFinalPrice(100) == 9.0;
    }

    private static boolean testAboveDiscountBoundary() {
        AgreementItem item = new AgreementItem(1, "A1", 20.0);
        item.addDiscount(100, 50.0);
        return item.calculateFinalPrice(150) == 10.0;
    }

    private static boolean testMultipleDiscountRules() {
        AgreementItem item = new AgreementItem(1, "A1", 100.0);
        item.addDiscount(10, 5.0);
        item.addDiscount(50, 20.0);
        // Should pick 20% for 60 units
        return item.calculateFinalPrice(60) == 80.0;
    }

    private static boolean testSupplierCreation() {
        Supplier s = new Supplier(123, "Test", "Bank", "Net30");
        return s.getCompanyId() == 123 && s.getName().equals("Test");
    }

    private static boolean testAddContact() {
        Supplier s = new Supplier(1, "S", "B", "T");
        s.addContact(new ContactPerson("P", "E", "1"));
        return s.getContacts().size() == 1;
    }

    private static boolean testAgreementDeliveryType() {
        Agreement a = new Agreement(Agreement.DeliveryType.SELF_PICKUP);
        return a.getDeliveryType() == Agreement.DeliveryType.SELF_PICKUP;
    }

    private static boolean testZeroQuantity() {
        AgreementItem item = new AgreementItem(1, "A1", 10.0);
        return item.calculateFinalPrice(0) == 10.0;
    }

    private static boolean testItemLookup() {
        Agreement a = new Agreement(Agreement.DeliveryType.UPON_ORDER);
        a.addItem(new AgreementItem(505, "CAT", 5.0));
        return a.getItems().containsKey(505);
    }

    private static boolean testDiscountRuleIntegrity() {
        DiscountRule rule = new DiscountRule(10, 15.5);
        return rule.getMinQuantity() == 10 && rule.getDiscountPct() == 15.5;
    }
}
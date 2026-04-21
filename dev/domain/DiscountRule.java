package domain;

/**
 * Represents a single pricing rule in the quantity table.
 * Matches the Domain Layer definition in the Class Diagram.
 */
public class DiscountRule {
    private int minQuantity;
    private double discountPct;

    public DiscountRule(int minQuantity, double discountPct) {
        this.minQuantity = minQuantity;
        this.discountPct = discountPct;
    }

    // Getters
    public int getMinQuantity() { 
        return minQuantity; 
    }

    public double getDiscountPct() { 
        return discountPct; 
    }
}
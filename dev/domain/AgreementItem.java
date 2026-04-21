package domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a specific item included in a supplier agreement.
 * Responsible for calculating pricing based on quantity discounts.
 */
public class AgreementItem {
    private int itemId;
    private String catalogId;
    private double basePrice;
    
    // Multiplicity 1 -> * with DiscountRule
    private List<DiscountRule> discountRules;

    public AgreementItem(int itemId, String catalogId, double basePrice) {
        this.itemId = itemId;
        this.catalogId = catalogId;
        this.basePrice = basePrice;
        this.discountRules = new ArrayList<>();
    }

    /**
     * Adds a new discount rule to this item's quantity scale.
     */
    public void addDiscount(int minQuantity, double discountPct) {
        this.discountRules.add(new DiscountRule(minQuantity, discountPct));
    }

    /**
     * Calculates the final price per unit based on the requested quantity.
     * Applies the highest applicable discount from the "Quantity Table".
     */
    public double calculateFinalPrice(int quantity) {
        double maxDiscount = 0;
        for (DiscountRule rule : discountRules) {
            if (quantity >= rule.getMinQuantity()) {
                if (rule.getDiscountPct() > maxDiscount) {
                    maxDiscount = rule.getDiscountPct();
                }
            }
        }
        return basePrice * (1 - (maxDiscount / 100));
    }

    // Getters
    public int getItemId() { return itemId; }
    public String getCatalogId() { return catalogId; }
    public double getBasePrice() { return basePrice; }
}
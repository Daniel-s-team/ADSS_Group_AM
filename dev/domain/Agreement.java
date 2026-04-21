package domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the business agreement with a supplier.
 * Matches the Domain Layer definition in the Class Diagram.
 */
public class Agreement {
    // Enum to handle the different delivery methods mentioned in the requirements
    public enum DeliveryType { FIXED_DAYS, UPON_ORDER, SELF_PICKUP }

    private DeliveryType deliveryType;
    private List<String> deliveryDays;
    
    // Multiplicity 1 -> * with AgreementItem
    // Using a Map for quick lookup of items by their ID
    private Map<Integer, AgreementItem> items;

    public Agreement(DeliveryType deliveryType) {
        this.deliveryType = deliveryType;
        this.deliveryDays = new ArrayList<>();
        this.items = new HashMap<>();
    }

    public void addDay(String day) {
        this.deliveryDays.add(day);
    }

    public void addItem(AgreementItem item) {
        this.items.put(item.getItemId(), item);
    }

    // Getters
    public DeliveryType getDeliveryType() { return deliveryType; }
    public List<String> getDeliveryDays() { return deliveryDays; }
    public Map<Integer, AgreementItem> getItems() { return items; }
}
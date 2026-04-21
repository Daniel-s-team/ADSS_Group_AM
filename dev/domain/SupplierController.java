package domain;

import java.util.*;

public class SupplierController {
    private Map<Integer, Supplier> suppliers = new HashMap<>();

    public void addSupplier(Supplier s) { suppliers.put(s.getCompanyId(), s); }
    public Supplier getSupplierById(int id) { return suppliers.get(id); }
    public Collection<Supplier> getAllSuppliers() { return suppliers.values(); }
}
package Assign2;

import java.time.LocalDate;
import java.util.*;

class RentalService {
    private Map<String, Property> properties = new LinkedHashMap<>();
    private Map<String, Tenant> tenants = new LinkedHashMap<>();
    private Map<String, Lease> leases = new LinkedHashMap<>();
    private double collectedThisMonth = 0.0;

    public void addProperty(Property p) { properties.put(p.getPropertyId(), p); }
    public void listAllProperties() { properties.values().forEach(Property::display); }
    public void addTenant(Tenant t) { tenants.put(t.getTenantId(), t); }
    public void listAllTenants() { tenants.values().forEach(Tenant::display); }

    public Lease createLease(String leaseId, String propertyId, String tenantId, LocalDate start, LocalDate end, String cycle) {
        Property p = properties.get(propertyId);
        Tenant t = tenants.get(tenantId);
        if (p == null || t == null || p.isOccupied() || t.isBlacklisted()) return null;
        Lease lease = new Lease(leaseId, propertyId, tenantId, start, end, cycle, p.getRent());
        lease.activate();
        leases.put(leaseId, lease);
        p.setOccupied(true);
        t.addLease(leaseId);
        return lease;
    }

    public void collectRent(String leaseId) { collectRent(leaseId, leases.get(leaseId).getMonthlyRentDue()); }
    public void collectRent(String leaseId, double amount) { collectRent(leaseId, amount, false); }
    public void collectRent(String leaseId, double amount, boolean isLate) {
        Lease lease = leases.get(leaseId);
        if (lease == null || lease.getStatus() != Lease.Status.ACTIVE) return;
        if (isLate) lease.chargeToBalance(lease.getMonthlyRentDue() * 0.02);
        lease.applyPayment(amount);
        collectedThisMonth += amount;
    }

    public void terminateLease(String leaseId) {
        Lease lease = leases.get(leaseId);
        if (lease != null && lease.terminate()) {
            properties.get(lease.getPropertyId()).setOccupied(false);
            tenants.get(lease.getTenantId()).removeLease(leaseId);
        }
    }

    public void generateStatement(String tenantId) {
        Tenant t = tenants.get(tenantId);
        if (t == null) return;
        double totalDue = 0;
        for (String lid : t.getActiveLeases()) {
            Lease l = leases.get(lid);
            if (l != null) { l.display(); totalDue += l.getBalance(); }
        }
        System.out.printf("Total outstanding balance: %.2f%n", totalDue);
    }

    public void printMonthlyIncomeReport() { System.out.printf("Collected this month: %.2f%n", collectedThisMonth); }
    public void printOccupancyReport() {
        long occ = properties.values().stream().filter(Property::isOccupied).count();
        System.out.printf("Occupied: %d | Total: %d%n", occ, properties.size());
    }
}

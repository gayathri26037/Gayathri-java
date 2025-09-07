package Assign2;

import java.util.*;

class Tenant {
    private String tenantId;
    private String name;
    private String contact;
    private double deposit;
    private List<String> activeLeases;
    private boolean blacklisted;

    private static int tenantCount = 0;

    public Tenant(String tenantId, String name, String contact, double deposit) {
        this.tenantId = tenantId;
        this.name = name;
        this.contact = contact;
        this.deposit = deposit;
        this.activeLeases = new ArrayList<>();
        this.blacklisted = false;
        tenantCount++;
    }

    public double getDeposit() { return deposit; }
    private void setDeposit(double deposit) { this.deposit = deposit; }

    public void adjustDeposit(double delta) {
        if (delta < 0 && Math.abs(delta) > deposit) {
            System.out.println("Cannot reduce deposit below zero.");
            return;
        }
        this.deposit += delta;
    }

    public String getTenantId() { return tenantId; }
    public String getName() { return name; }
    public String getContact() { return contact; }
    public List<String> getActiveLeases() { return Collections.unmodifiableList(activeLeases); }
    public boolean isBlacklisted() { return blacklisted; }

    public void addLease(String leaseId) { if (!activeLeases.contains(leaseId)) activeLeases.add(leaseId); }
    public void removeLease(String leaseId) { activeLeases.remove(leaseId); }

    public void display() {
        System.out.printf("Tenant %s: %s | Contact: %s | Deposit: %.2f | Active Leases: %s%n",
                tenantId, name, contact, deposit, activeLeases);
    }

    public void blacklist() { this.blacklisted = true; }
    public void whitelist() { this.blacklisted = false; }
}

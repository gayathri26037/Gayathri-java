package Assign2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class Lease {
    public enum Status { PENDING, ACTIVE, TERMINATED }

    private String leaseId;
    private String propertyId;
    private String tenantId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String rentCycle;
    private Status status;
    private double monthlyRentDue;
    private double balance;

    public Lease(String leaseId, String propertyId, String tenantId, LocalDate startDate, LocalDate endDate, String rentCycle, double monthlyRentDue) {
        this.leaseId = leaseId;
        this.propertyId = propertyId;
        this.tenantId = tenantId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rentCycle = rentCycle;
        this.monthlyRentDue = monthlyRentDue;
        this.balance = 0.0;
        this.status = Status.PENDING;
    }

    public Status getStatus() { return status; }
    public boolean activate() { if (status == Status.PENDING) { status = Status.ACTIVE; return true; } return false; }
    public boolean terminate() { if (status != Status.TERMINATED) { status = Status.TERMINATED; return true; } return false; }

    public String getLeaseId() { return leaseId; }
    public String getPropertyId() { return propertyId; }
    public String getTenantId() { return tenantId; }
    public double getMonthlyRentDue() { return monthlyRentDue; }
    public double getBalance() { return balance; }

    public void applyPayment(double amount) { if (amount > 0) { balance -= amount; if (balance < 0) balance = 0; } }
    public void chargeToBalance(double amount) { if (amount > 0) balance += amount; }

    public void display() {
        DateTimeFormatter fmt = DateTimeFormatter.ISO_DATE;
        System.out.printf("Lease %s | Property: %s | Tenant: %s | %s -> %s | Status: %s | Due: %.2f | Balance: %.2f%n",
                leaseId, propertyId, tenantId, startDate.format(fmt), endDate.format(fmt), status, monthlyRentDue, balance);
    }
}

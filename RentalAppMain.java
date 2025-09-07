package Assign2;

import java.time.LocalDate;

public class RentalAppMain {
    public static void main(String[] args) {
        RentalService service = new RentalService();

        // Properties
        Property a1 = new Apartment("A100", "12 Green St, Apt 3B", 1200.0, 3, true, 50.0);
        Property h1 = new House("H200", "45 Oak Lane", 2000.0, 150.0, true, 100.0);
        service.addProperty(a1);
        service.addProperty(h1);

        // Tenants
        Tenant t1 = new Tenant("T001", "Priya Sharma", "+91-98765-43210", 1200.0);
        service.addTenant(t1);

        // Lease
        Lease l1 = service.createLease("L1000", "A100", "T001", LocalDate.of(2025, 9, 1), LocalDate.of(2026, 8, 31), "Monthly");

        // Rent collection
        service.collectRent("L1000");
        service.printMonthlyIncomeReport();
        service.printOccupancyReport();
        service.generateStatement("T001");

        // Terminate lease
        service.terminateLease("L1000");
        service.printOccupancyReport();
    }
}

package Assign2;

class Apartment extends Property {
    private int floorNumber;
    private boolean hasElevator;
    private double hoaFee;

    public static final String APARTMENT_RULES = "No pets in common areas; Quiet hours 10pm-7am";

    public Apartment(String propertyId, String address, double rent, int floorNumber, boolean hasElevator, double hoaFee) {
        super(propertyId, address, "Apartment", rent);
        this.floorNumber = floorNumber;
        this.hasElevator = hasElevator;
        this.hoaFee = hoaFee;
    }

    @Override
    public double maintenanceCharge() {
        return rent * 0.05 + hoaFee;
    }

    @Override
    public void display() {
        System.out.printf("Apartment %s: %s | Floor: %d | Rent: %.2f | HOA: %.2f | %s%n",
                propertyId, address, floorNumber, rent, hoaFee, occupied ? "Occupied" : "Available");
    }

    public void showRules() { System.out.println("Apartment rules: " + APARTMENT_RULES); }
}

package Assign2;

class House extends Property {
    private double yardSize;
    private boolean hasGarage;
    private double upkeepFlatFee;

    public static final String HOUSE_RULES = "Owner responsible for garden; No subletting without permission.";

    public House(String propertyId, String address, double rent, double yardSize, boolean hasGarage, double upkeepFlatFee) {
        super(propertyId, address, "House", rent);
        this.yardSize = yardSize;
        this.hasGarage = hasGarage;
        this.upkeepFlatFee = upkeepFlatFee;
    }

    @Override
    public double maintenanceCharge() {
        return upkeepFlatFee + rent * 0.02;
    }

    @Override
    public void display() {
        System.out.printf("House %s: %s | Yard: %.1fm2 | Rent: %.2f | Upkeep: %.2f | %s%n",
                propertyId, address, yardSize, rent, upkeepFlatFee, occupied ? "Occupied" : "Available");
    }

    public void showRules() { System.out.println("House rules: " + HOUSE_RULES); }
}

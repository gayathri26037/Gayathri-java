package Assign2;

abstract class Property {
    protected String propertyId;
    protected String address;
    protected String type;
    protected double rent;
    protected boolean occupied;

    protected static int propertyCount = 0;

    public Property(String propertyId, String address, String type, double rent) {
        this.propertyId = propertyId;
        this.address = address;
        this.type = type;
        this.rent = rent;
        this.occupied = false;
        propertyCount++;
    }

    public String getPropertyId() { return propertyId; }
    public String getAddress() { return address; }
    public String getType() { return type; }
    public double getRent() { return rent; }
    public boolean isOccupied() { return occupied; }

    public void setAddress(String address) { this.address = address; }
    public void setRent(double rent) { this.rent = rent; }
    public void setOccupied(boolean occupied) { this.occupied = occupied; }

    public void listProperty() {
        System.out.printf("Property %s listed: %s (%s) - Rent: %.2f - %s%n",
                propertyId, address, type, rent, occupied ? "Occupied" : "Available");
    }

    public abstract double maintenanceCharge();

    public void display() {
        System.out.printf("[%s] %s | %s | Rent: %.2f | %s%n",
                propertyId, address, type, rent, occupied ? "Occupied" : "Available");
    }
}

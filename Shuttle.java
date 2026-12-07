public class Shuttle extends Vehicle {
    private String fuelType;

    public Shuttle() {
        this("", "", 0, true, "Gas");
    }

    public Shuttle(String id, String name, int seats, boolean available, String fuelType) {
        super(id, name, seats, available);
        this.fuelType = fuelType;
    }

    public Shuttle(Shuttle other) {
        this(other.getVehicleId(), other.getVehicleName(), other.getSeatingCapacity(),
                other.isAvailable(), other.fuelType);
    }

    public String getFuelType() { return fuelType; }

    @Override
    public String getType() { return "Campus Shuttle"; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Fuel Type: " + fuelType);
    }

    @Override
    public String toFileString() {
        return getVehicleId() + "|" + getVehicleName() + "|" + getSeatingCapacity()
                + "|" + isAvailable() + "|" + fuelType;
    }
}

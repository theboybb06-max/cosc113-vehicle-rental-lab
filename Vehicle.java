public class Vehicle {
    private String vehicleId;
    private String vehicleName;
    private int seatingCapacity;
    private boolean available;

    public Vehicle() {
        this("", "", 0, true);
    }

    public Vehicle(String vehicleId, String vehicleName, int seatingCapacity, boolean available) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.seatingCapacity = seatingCapacity;
        this.available = available;
    }

    public Vehicle(Vehicle other) {
        this(other.vehicleId, other.vehicleName, other.seatingCapacity, other.available);
    }

    public String getVehicleId() { return vehicleId; }
    public String getVehicleName() { return vehicleName; }
    public int getSeatingCapacity() { return seatingCapacity; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public String getType() { return "Vehicle"; }

    public void displayInfo() {
        System.out.println(vehicleId + " | " + vehicleName + " | Seats: " + seatingCapacity
                + " | Available: " + available + " | Type: " + getType());
    }

    public String toFileString() {
        return vehicleId + "|" + vehicleName + "|" + seatingCapacity + "|" + available;
    }
}

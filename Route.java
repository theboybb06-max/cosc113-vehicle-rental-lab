public class Route {
    private String routeId;
    private String pickupLocation;
    private String dropoffLocation;

    public Route() {
        this("", "", "");
    }

    public Route(String routeId, String pickupLocation, String dropoffLocation) {
        this.routeId = routeId;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
    }

    public Route(Route other) {
        this(other.routeId, other.pickupLocation, other.dropoffLocation);
    }

    public String getRouteId() { return routeId; }
    public String getPickupLocation() { return pickupLocation; }
    public String getDropoffLocation() { return dropoffLocation; }

    public void displayInfo() {
        System.out.println(routeId + " | " + pickupLocation + " -> " + dropoffLocation);
    }

    public String toFileString() {
        return routeId + "|" + pickupLocation + "|" + dropoffLocation;
    }
}

import java.io.*;
import java.util.Scanner;

public class TransportationSystem {
    private Vehicle[] vehicles = new Vehicle[100];
    private Student[] students = new Student[200];
    private Driver[] drivers = new Driver[100];
    private Route[] routes = new Route[100];
    private Trip[] trips = new Trip[200];

    private int vehicleCount, studentCount, driverCount, routeCount, tripCount;

    public TransportationSystem() {
        loadAllData();
    }

    private void loadAllData() {
        loadVehicles();
        loadStudents();
        loadDrivers();
        loadRoutes();
        loadTrips();
    }

    private void loadVehicles() {
        try (BufferedReader br = new BufferedReader(new FileReader("vehicles.txt"))) {
            String line;
            while ((line = br.readLine()) != null && vehicleCount < vehicles.length) {
                String[] p = line.split("\\\\|");
                if (p.length >= 5) {
                    vehicles[vehicleCount++] = new Shuttle(p[0], p[1], Integer.parseInt(p[2]),
                            Boolean.parseBoolean(p[3]), p[4]);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("vehicles.txt not found. Starting with sample/empty vehicle data.");
        } catch (Exception e) { System.out.println("Some vehicle records could not be loaded."); }
    }

    private void loadStudents() {
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null && studentCount < students.length) {
                String[] p = line.split("\\\\|", -1);
                if (p.length == 4) students[studentCount++] = new Student(p[0], p[1], p[2], p[3]);
            }
        } catch (FileNotFoundException e) {
            System.out.println("students.txt not found. Starting with sample/empty student data.");
        } catch (Exception e) { System.out.println("Some student records could not be loaded."); }
    }

    private void loadDrivers() {
        try (BufferedReader br = new BufferedReader(new FileReader("drivers.txt"))) {
            String line;
            while ((line = br.readLine()) != null && driverCount < drivers.length) {
                String[] p = line.split("\\\\|", -1);
                if (p.length == 4) drivers[driverCount++] = new Driver(p[0], p[1], p[2], p[3]);
            }
        } catch (FileNotFoundException e) {
            System.out.println("drivers.txt not found. Starting with sample/empty driver data.");
        } catch (Exception e) { System.out.println("Some driver records could not be loaded."); }
    }

    private void loadRoutes() {
        try (BufferedReader br = new BufferedReader(new FileReader("routes.txt"))) {
            String line;
            while ((line = br.readLine()) != null && routeCount < routes.length) {
                String[] p = line.split("\\\\|", -1);
                if (p.length == 3) routes[routeCount++] = new Route(p[0], p[1], p[2]);
            }
        } catch (FileNotFoundException e) {
            System.out.println("routes.txt not found. Starting with sample/empty route data.");
        } catch (Exception e) { System.out.println("Some route records could not be loaded."); }
    }

    private void loadTrips() {
        try (BufferedReader br = new BufferedReader(new FileReader("trips.txt"))) {
            String line;
            while ((line = br.readLine()) != null && tripCount < trips.length) {
                String[] p = line.split("\\\\|", -1);
                if (p.length >= 8) {
                    Trip trip = new Trip(p[0], p[1], p[2], p[3], p[4], p[5], p[6]);
                    trip.loadPassengers(p[7]);
                    trips[tripCount++] = trip;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("trips.txt not found. Starting with sample/empty trip data.");
        } catch (Exception e) { System.out.println("Some trip records could not be loaded."); }
    }

    private void saveVehicles() {
        try (PrintWriter out = new PrintWriter(new FileWriter("vehicles.txt"))) {
            for (int i = 0; i < vehicleCount; i++) out.println(vehicles[i].toFileString());
        } catch (IOException e) { System.out.println("Could not save vehicles."); }
    }
    private void saveStudents() {
        try (PrintWriter out = new PrintWriter(new FileWriter("students.txt"))) {
            for (int i = 0; i < studentCount; i++) out.println(students[i].toFileString());
        } catch (IOException e) { System.out.println("Could not save students."); }
    }
    private void saveDrivers() {
        try (PrintWriter out = new PrintWriter(new FileWriter("drivers.txt"))) {
            for (int i = 0; i < driverCount; i++) out.println(drivers[i].toFileString());
        } catch (IOException e) { System.out.println("Could not save drivers."); }
    }
    private void saveRoutes() {
        try (PrintWriter out = new PrintWriter(new FileWriter("routes.txt"))) {
            for (int i = 0; i < routeCount; i++) out.println(routes[i].toFileString());
        } catch (IOException e) { System.out.println("Could not save routes."); }
    }
    private void saveTrips() {
        try (PrintWriter out = new PrintWriter(new FileWriter("trips.txt"))) {
            for (int i = 0; i < tripCount; i++) out.println(trips[i].toFileString());
        } catch (IOException e) { System.out.println("Could not save trips."); }
    }

    private boolean idExists(String id, String type) {
        if (type.equals("vehicle")) for (int i=0;i<vehicleCount;i++) if (vehicles[i].getVehicleId().equalsIgnoreCase(id)) return true;
        if (type.equals("student")) for (int i=0;i<studentCount;i++) if (students[i].getId().equalsIgnoreCase(id)) return true;
        if (type.equals("driver")) for (int i=0;i<driverCount;i++) if (drivers[i].getId().equalsIgnoreCase(id)) return true;
        if (type.equals("route")) for (int i=0;i<routeCount;i++) if (routes[i].getRouteId().equalsIgnoreCase(id)) return true;
        if (type.equals("trip")) for (int i=0;i<tripCount;i++) if (trips[i].getTripId().equalsIgnoreCase(id)) return true;
        return false;
    }

    public void addVehicle(String id, String name, int seats, String fuel) {
        if (vehicleCount == vehicles.length || idExists(id, "vehicle") || seats < 1) {
            System.out.println("Vehicle not added. Check duplicate ID, seat count, or array capacity."); return;
        }
        vehicles[vehicleCount++] = new Shuttle(id, name, seats, true, fuel);
        saveVehicles();
        System.out.println("Vehicle added.");
    }

    public void addStudent(String id, String name, String phone, String major) {
        if (studentCount == students.length || idExists(id, "student")) { System.out.println("Student not added. Duplicate ID or full list."); return; }
        students[studentCount++] = new Student(id, name, phone, major);
        saveStudents();
        System.out.println("Student added.");
    }

    public void addDriver(String id, String name, String phone, String license) {
        if (driverCount == drivers.length || idExists(id, "driver")) { System.out.println("Driver not added. Duplicate ID or full list."); return; }
        drivers[driverCount++] = new Driver(id, name, phone, license);
        saveDrivers();
        System.out.println("Driver added.");
    }

    public void addRoute(String id, String pickup, String dropoff) {
        if (routeCount == routes.length || idExists(id, "route")) { System.out.println("Route not added. Duplicate ID or full list."); return; }
        routes[routeCount++] = new Route(id, pickup, dropoff);
        saveRoutes();
        System.out.println("Route added.");
    }

    private Vehicle findVehicle(String id) {
        for (int i=0;i<vehicleCount;i++) if (vehicles[i].getVehicleId().equalsIgnoreCase(id)) return vehicles[i];
        return null;
    }
    private Student findStudent(String id) {
        for (int i=0;i<studentCount;i++) if (students[i].getId().equalsIgnoreCase(id)) return students[i];
        return null;
    }
    private Driver findDriver(String id) {
        for (int i=0;i<driverCount;i++) if (drivers[i].getId().equalsIgnoreCase(id)) return drivers[i];
        return null;
    }
    private Route findRoute(String id) {
        for (int i=0;i<routeCount;i++) if (routes[i].getRouteId().equalsIgnoreCase(id)) return routes[i];
        return null;
    }
    private Trip findTrip(String id) {
        for (int i=0;i<tripCount;i++) if (trips[i].getTripId().equalsIgnoreCase(id)) return trips[i];
        return null;
    }

    public void scheduleTrip(String tripId, String routeId, String vehicleId, String driverId, String date, String time) {
        Vehicle vehicle = findVehicle(vehicleId);
        if (tripCount == trips.length || idExists(tripId, "trip") || findRoute(routeId) == null
                || vehicle == null || findDriver(driverId) == null) {
            System.out.println("Trip not scheduled. Check IDs or available space."); return;
        }
        if (!vehicle.isAvailable()) { System.out.println("That vehicle is unavailable."); return; }
        for (int i=0;i<tripCount;i++) {
            Trip old = trips[i];
            if (old.getDate().equals(date) && old.getTime().equals(time)
                    && (old.getVehicleId().equalsIgnoreCase(vehicleId) || old.getDriverId().equalsIgnoreCase(driverId))) {
                System.out.println("Vehicle or driver already has a trip at that date and time."); return;
            }
        }
        trips[tripCount++] = new Trip(tripId, routeId, vehicleId, driverId, date, time, "Scheduled");
        saveTrips();
        System.out.println("Trip scheduled.");
    }

    public void reserveTrip(String tripId, String studentId) {
        Trip trip = findTrip(tripId);
        Student student = findStudent(studentId);
        if (trip == null || student == null) { System.out.println("Trip or student ID was not found."); return; }
        if (!trip.getStatus().equalsIgnoreCase("Scheduled")) { System.out.println("This trip is not accepting reservations."); return; }
        Vehicle vehicle = findVehicle(trip.getVehicleId());
        if (vehicle == null) { System.out.println("Trip vehicle was not found."); return; }
        if (trip.addPassenger(studentId, vehicle.getSeatingCapacity())) {
            saveTrips();
            System.out.println("Reservation successful.");
        } else {
            System.out.println("Reservation failed: duplicate reservation or shuttle is full.");
        }
    }

    public void updateTripStatus(String tripId, String status) {
        Trip trip = findTrip(tripId);
        if (trip == null) { System.out.println("Trip not found."); return; }
        trip.setStatus(status);
        saveTrips();
        System.out.println("Trip status updated.");
    }

    public void showVehicles() {
        if (vehicleCount == 0) System.out.println("No vehicles registered.");
        for (int i=0;i<vehicleCount;i++) vehicles[i].displayInfo();
    }
    public void showStudents() {
        if (studentCount == 0) System.out.println("No students registered.");
        for (int i=0;i<studentCount;i++) students[i].displayInfo();
    }
    public void showDrivers() {
        if (driverCount == 0) System.out.println("No drivers registered.");
        for (int i=0;i<driverCount;i++) drivers[i].displayInfo();
    }
    public void showRoutes() {
        if (routeCount == 0) System.out.println("No routes created.");
        for (int i=0;i<routeCount;i++) routes[i].displayInfo();
    }
    public void showTrips() {
        if (tripCount == 0) System.out.println("No trips scheduled.");
        for (int i=0;i<tripCount;i++) {
            trips[i].displayInfo();
            System.out.println("Passenger IDs: " + trips[i].passengersToFileString());
        }
    }

    // Overloaded method: display all trips or trips for one student.
    public void showTrips(String studentId) {
        boolean found = false;
        for (int i=0;i<tripCount;i++) {
            if (trips[i].hasPassenger(studentId)) {
                trips[i].displayInfo();
                found = true;
            }
        }
        if (!found) System.out.println("No reservations found for that student.");
    }

    public void run(Scanner input) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\\n=== CAMPUS SHUTTLE MANAGEMENT ===");
            System.out.println("1. Add vehicle");
            System.out.println("2. Add student");
            System.out.println("3. Add driver");
            System.out.println("4. Add route");
            System.out.println("5. Schedule trip");
            System.out.println("6. Reserve a trip for a student");
            System.out.println("7. View vehicles");
            System.out.println("8. View students");
            System.out.println("9. View drivers");
            System.out.println("10. View routes");
            System.out.println("11. View all trips");
            System.out.println("12. View trips reserved by student");
            System.out.println("13. Update trip status");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            try { choice = Integer.parseInt(input.nextLine()); }
            catch (NumberFormatException e) { System.out.println("Enter a number."); continue; }

            switch (choice) {
                case 1:
                    System.out.print("Vehicle ID: "); String vid=input.nextLine();
                    System.out.print("Vehicle name: "); String vn=input.nextLine();
                    int seats=readPositiveInt(input, "Seating capacity: ");
                    System.out.print("Fuel type: "); String fuel=input.nextLine();
                    addVehicle(vid,vn,seats,fuel); break;
                case 2:
                    System.out.print("Student ID: "); String sid=input.nextLine();
                    System.out.print("Student name: "); String sn=input.nextLine();
                    System.out.print("Phone: "); String sp=input.nextLine();
                    System.out.print("Major: "); String major=input.nextLine();
                    addStudent(sid,sn,sp,major); break;
                case 3:
                    System.out.print("Driver ID: "); String did=input.nextLine();
                    System.out.print("Driver name: "); String dn=input.nextLine();
                    System.out.print("Phone: "); String dp=input.nextLine();
                    System.out.print("License number: "); String lic=input.nextLine();
                    addDriver(did,dn,dp,lic); break;
                case 4:
                    System.out.print("Route ID: "); String rid=input.nextLine();
                    System.out.print("Pickup location: "); String pickup=input.nextLine();
                    System.out.print("Drop-off location: "); String drop=input.nextLine();
                    addRoute(rid,pickup,drop); break;
                case 5:
                    System.out.print("Trip ID: "); String tid=input.nextLine();
                    System.out.print("Route ID: "); String trid=input.nextLine();
                    System.out.print("Vehicle ID: "); String tvid=input.nextLine();
                    System.out.print("Driver ID: "); String tdid=input.nextLine();
                    System.out.print("Date (YYYY-MM-DD): "); String date=input.nextLine();
                    System.out.print("Time (e.g. 08:30 AM): "); String time=input.nextLine();
                    scheduleTrip(tid,trid,tvid,tdid,date,time); break;
                case 6:
                    System.out.print("Trip ID: "); String rtrip=input.nextLine();
                    System.out.print("Student ID: "); String rstudent=input.nextLine();
                    reserveTrip(rtrip,rstudent); break;
                case 7: showVehicles(); break;
                case 8: showStudents(); break;
                case 9: showDrivers(); break;
                case 10: showRoutes(); break;
                case 11: showTrips(); break;
                case 12:
                    System.out.print("Student ID: "); showTrips(input.nextLine()); break;
                case 13:
                    System.out.print("Trip ID: "); String updateId=input.nextLine();
                    System.out.print("New status (Scheduled/In Progress/Completed/Cancelled): ");
                    updateTripStatus(updateId,input.nextLine()); break;
                case 0:
                    saveVehicles(); saveStudents(); saveDrivers(); saveRoutes(); saveTrips();
                    System.out.println("Data saved. Goodbye!"); break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private int readPositiveInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(input.nextLine());
                if (value > 0) return value;
            } catch (NumberFormatException e) { }
            System.out.println("Enter a whole number greater than zero.");
        }
    }
}

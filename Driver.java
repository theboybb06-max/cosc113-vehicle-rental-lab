public class Driver extends Person {
    private String licenseNumber;

    public Driver() {
        this("", "", "", "");
    }

    public Driver(String id, String name, String phone, String licenseNumber) {
        super(id, name, phone);
        this.licenseNumber = licenseNumber;
    }

    public Driver(Driver other) {
        this(other.getId(), other.getName(), other.getPhone(), other.licenseNumber);
    }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    @Override
    public String getRole() { return "Driver"; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("License Number: " + licenseNumber);
    }

    public String toFileString() {
        return getId() + "|" + getName() + "|" + getPhone() + "|" + licenseNumber;
    }
}

public class Student extends Person {
    private String major;

    public Student() {
        this("", "", "", "");
    }

    public Student(String id, String name, String phone, String major) {
        super(id, name, phone);
        this.major = major;
    }

    public Student(Student other) {
        this(other.getId(), other.getName(), other.getPhone(), other.major);
    }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    @Override
    public String getRole() { return "Student"; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Major: " + major);
    }

    public String toFileString() {
        return getId() + "|" + getName() + "|" + getPhone() + "|" + major;
    }
}

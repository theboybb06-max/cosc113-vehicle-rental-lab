public abstract class Person {
    private String id;
    private String name;
    private String phone;

    public Person() {
        this("", "", "");
    }

    public Person(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public Person(Person other) {
        this(other.id, other.name, other.phone);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }

    public abstract String getRole();

    public void displayInfo() {
        System.out.println(getRole() + " ID: " + id + " | Name: " + name + " | Phone: " + phone);
    }
}

package model;

public class Customer {
    private int id;
    private String name;
    private String phone;

    // Constructors
    public Customer() {}

    public Customer(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    // Overloaded method
    public void updateDetails(String name) {
        this.name = name;
    }

    public void updateDetails(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    // Methods
    public String getDisplayInfo() {
        return id + " - " + name + " (" + phone + ")";
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
}
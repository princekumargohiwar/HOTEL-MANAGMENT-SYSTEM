package model;

public class Room {
    private int roomNumber;
    private String type;
    private boolean isOccupied;
    private double price;

    // Constructors
    public Room() {}

    public Room(int roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.isOccupied = false;
    }

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    // Methods
    public boolean isAvailable() {
        return !isOccupied;
    }

    public void checkIn() {
        isOccupied = true;
    }

    public void checkOut() {
        isOccupied = false;
    }

    // Overloaded method
    public void updateRoom(String type) {
        this.type = type;
    }

    public void updateRoom(String type, double price) {
        this.type = type;
        this.price = price;
    }

    // Getters & Setters
    public int getRoomNumber() { return roomNumber; }
    public String getType() { return type; }
    public boolean isOccupied() { return isOccupied; }
    public double getPrice() { return price; }

    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; }
    public void setType(String type) { this.type = type; }
    public void setOccupied(boolean occupied) { isOccupied = occupied; }
    public void setPrice(double price) { this.price = price; }
}
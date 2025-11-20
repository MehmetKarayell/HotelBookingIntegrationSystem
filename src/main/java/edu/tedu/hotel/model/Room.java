package edu.tedu.hotel.model;

public class Room {

    private int roomNumber;
    private boolean available;
    private double price;

    public Room(int roomNumber, boolean available, double price) {
        this.roomNumber = roomNumber;
        this.available = available;
        this.price = price;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public double getPrice() {
        return price;
    }
}

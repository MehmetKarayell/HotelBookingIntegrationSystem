package edu.tedu.hotel.model;

public class Guest {

    private String name;
    private int id;
    private double balance;

    public Guest(String name, int id, double balance) {
        this.name = name;
        this.id = id;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public void deduct(double amount) {
        this.balance -= amount;
    }
}

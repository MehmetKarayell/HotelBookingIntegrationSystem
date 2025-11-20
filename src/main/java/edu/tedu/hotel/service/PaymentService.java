package edu.tedu.hotel.service;

import edu.tedu.hotel.model.Guest;

public class PaymentService {

    public boolean processPayment(Guest guest, double amount) {
        if (guest.getBalance() >= amount) {
            guest.deduct(amount);
            return true;
        }
        return false;
    }
}

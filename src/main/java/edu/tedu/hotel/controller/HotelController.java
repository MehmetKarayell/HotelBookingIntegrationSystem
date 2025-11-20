package edu.tedu.hotel.controller;

import edu.tedu.hotel.model.Guest;
import edu.tedu.hotel.model.Room;
import edu.tedu.hotel.service.BookingService;

public class HotelController {

    private BookingService bookingService;

    public HotelController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    public boolean makeReservation(Guest guest, Room room) {
        return bookingService.bookRoom(guest, room);
    }
}

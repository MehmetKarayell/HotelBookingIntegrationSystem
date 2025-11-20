package edu.tedu.hotel.service;

import edu.tedu.hotel.model.Guest;
import edu.tedu.hotel.model.Room;
import edu.tedu.hotel.repository.BookingRepository;

public class BookingService {

    private BookingRepository repository;
    private AvailabilityService availabilityService;
    private PaymentService paymentService;

    public BookingService(BookingRepository repository,
                          AvailabilityService availabilityService,
                          PaymentService paymentService) {
        this.repository = repository;
        this.availabilityService = availabilityService;
        this.paymentService = paymentService;
    }

    public boolean bookRoom(Guest guest, Room room) {

        if (!availabilityService.checkAvailability(room.isAvailable())) {
            return false;
        }

        if (!paymentService.processPayment(guest, room.getPrice())) {
            return false;
        }

        boolean saved = repository.saveBooking(
                guest.getId(),
                room.getRoomNumber()
        );

        if (saved) {
            repository.updateRoomStatus(room.getRoomNumber());
        }

        return saved;
    }
}

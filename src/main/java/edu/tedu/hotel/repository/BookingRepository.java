package edu.tedu.hotel.repository;

public class BookingRepository {

    public boolean saveBooking(int guestId, int roomNumber) {
        return true;   // Simüle edilmiş veri kaydı
    }

    public void updateRoomStatus(int roomNumber) {
        System.out.println("Room status updated for room: " + roomNumber);
    }
}

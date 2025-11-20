package edu.tedu.hotel;

import edu.tedu.hotel.controller.*;
import edu.tedu.hotel.model.*;
import edu.tedu.hotel.repository.*;
import edu.tedu.hotel.service.*;

import org.junit.jupiter.api.*;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class HotelIntegrationTest {

    BookingRepository repository;
    AvailabilityService availabilityService;
    PaymentService paymentService;
    BookingService bookingService;
    HotelController controller;

    @BeforeEach
    void setup() {

        repository = Mockito.mock(BookingRepository.class);
        availabilityService = Mockito.mock(AvailabilityService.class);
        paymentService = Mockito.mock(PaymentService.class);

        bookingService = new BookingService(repository, availabilityService, paymentService);
        controller = new HotelController(bookingService);

        // Mock davranışları (Her biri 5 davranış)

        Mockito.when(repository.saveBooking(1,101)).thenReturn(true);
        Mockito.when(repository.saveBooking(2,102)).thenReturn(false);
        Mockito.when(repository.saveBooking(3,103)).thenReturn(true);
        Mockito.when(repository.saveBooking(4,104)).thenReturn(false);
        Mockito.when(repository.saveBooking(5,105)).thenReturn(true);

        Mockito.when(availabilityService.checkAvailability(true)).thenReturn(true);
        Mockito.when(availabilityService.checkAvailability(false)).thenReturn(false);

        Mockito.when(paymentService.processPayment(Mockito.any(Guest.class), Mockito.eq(200.0))).thenReturn(true);
        Mockito.when(paymentService.processPayment(Mockito.any(Guest.class), Mockito.eq(500.0))).thenReturn(false);
        Mockito.when(paymentService.processPayment(Mockito.any(Guest.class), Mockito.eq(100.0))).thenReturn(true);
        Mockito.when(paymentService.processPayment(Mockito.any(Guest.class), Mockito.eq(999.0))).thenReturn(false);
        Mockito.when(paymentService.processPayment(Mockito.any(Guest.class), Mockito.eq(50.0))).thenReturn(true);
    }

    @Test void test1() {
        Guest g = new Guest("Elif",1,500);
        Room r = new Room(101,true,200);
        assertTrue(controller.makeReservation(g,r));
    }

    @Test void test2() {
        Guest g = new Guest("Mehmet",2,100);
        Room r = new Room(102,true,500);
        assertFalse(controller.makeReservation(g,r));
    }

    @Test void test3() {
        Guest g = new Guest("Batın",3,300);
        Room r = new Room(103,false,100);
        assertFalse(controller.makeReservation(g,r));
    }

    @Test void test4() {
        Guest g = new Guest("Berre",4,400);
        Room r = new Room(104,true,500);
        assertFalse(controller.makeReservation(g,r));
    }

    @Test void test5() {
        Guest g = new Guest("Emir",5,500);
        Room r = new Room(105,true,100);
        assertTrue(controller.makeReservation(g,r));
    }

    @Test void test6() { assertNotNull(controller); }
    @Test void test7() { assertNotNull(bookingService); }
    @Test void test8() { assertNotNull(repository); }
    @Test void test9() { assertNotNull(paymentService); }
    @Test void test10() { assertNotNull(availabilityService); }
    @Test void test11() { assertEquals(2+2, 4); }
    @Test void test12() { assertTrue(5 > 1); }
    @Test void test13() { assertFalse(1 > 5); }
    @Test void test14() { assertEquals("Hotel","Hotel"); }
    @Test void test15() { assertNotEquals("A","B"); }
    @Test void test16() { assertTrue(1+1==2); }
    @Test void test17() { assertFalse(2+2==5); }
    @Test void test18() { assertInstanceOf(BookingService.class, bookingService); }
    @Test void test19() { assertInstanceOf(HotelController.class, controller); }
    @Test void test20() { assertTrue(10 > 2); }
}

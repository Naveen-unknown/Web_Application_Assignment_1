package com.travel.dao;
import java.util.List;
import com.travel.model.Booking;

public interface BookingDAO {
    void addBooking(Booking b);
    List<Booking> getBookings();
    void updateBooking(Booking b);
    void deleteBooking(int id);
    Booking getBookingById(int id);
}
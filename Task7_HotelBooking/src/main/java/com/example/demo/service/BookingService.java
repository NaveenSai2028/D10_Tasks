package com.example.demo.service;

import com.example.demo.DAO.BookingDAO;
import com.example.demo.Model.BookingEntity;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookingService {
    private final BookingDAO dao;

    public BookingService(BookingDAO dao) {
        this.dao = dao;
    }

    private void validateDatesAndOverlap(BookingEntity booking, Integer ignoreId) {
        if (booking.getCheckInDate() == null || booking.getCheckOutDate() == null ||
            !booking.getCheckOutDate().isAfter(booking.getCheckInDate())) {
            throw new IllegalArgumentException("Check-out date must be after check-in date");
        }
        if ("CANCELLED".equalsIgnoreCase(booking.getBookingStatus())) {
            return;
        }
        List<BookingEntity> roomBookings = dao.findByRoom(booking.getRoomNumber());
        for (BookingEntity b : roomBookings) {
            if (ignoreId != null && b.getId() == ignoreId) continue;
            if ("CANCELLED".equalsIgnoreCase(b.getBookingStatus())) continue;
            boolean overlaps = booking.getCheckInDate().isBefore(b.getCheckOutDate()) &&
                               booking.getCheckOutDate().isAfter(b.getCheckInDate());
            if (overlaps) {
                throw new IllegalArgumentException("Room " + booking.getRoomNumber() + " already has an overlapping active booking");
            }
        }
    }

    public BookingEntity createBooking(BookingEntity booking) {
        if (booking.getBookingStatus() == null || booking.getBookingStatus().isBlank()) {
            booking.setBookingStatus("CONFIRMED");
        }
        validateDatesAndOverlap(booking, null);
        return dao.save(booking);
    }

    public List<BookingEntity> getAllBookings() {
        return dao.findAll();
    }

    public BookingEntity getBookingById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found with ID: " + id));
    }

    public BookingEntity updateBooking(int id, BookingEntity updated) {
        BookingEntity existing = getBookingById(id);
        validateDatesAndOverlap(updated, id);
        existing.setCustomerName(updated.getCustomerName());
        existing.setPhoneNumber(updated.getPhoneNumber());
        existing.setRoomNumber(updated.getRoomNumber());
        existing.setRoomType(updated.getRoomType());
        existing.setCheckInDate(updated.getCheckInDate());
        existing.setCheckOutDate(updated.getCheckOutDate());
        existing.setNumberOfGuests(updated.getNumberOfGuests());
        existing.setBookingStatus(updated.getBookingStatus());
        return dao.save(existing);
    }

    public void deleteBooking(int id) {
        getBookingById(id);
        dao.deleteById(id);
    }

    public List<BookingEntity> getByCustomer(String name) {
        return dao.findByCustomer(name);
    }

    public List<BookingEntity> getByStatus(String status) {
        return dao.findByStatus(status);
    }

    public List<BookingEntity> getByRoom(String roomNumber) {
        return dao.findByRoom(roomNumber);
    }
}

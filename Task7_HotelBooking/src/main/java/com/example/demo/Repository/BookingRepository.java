package com.example.demo.Repository;

import com.example.demo.Model.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<BookingEntity, Integer> {
    List<BookingEntity> findByCustomerNameIgnoreCase(String customerName);
    List<BookingEntity> findByBookingStatusIgnoreCase(String bookingStatus);
    List<BookingEntity> findByRoomNumber(String roomNumber);
}

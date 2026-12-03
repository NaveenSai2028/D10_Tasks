package com.example.demo.DAO;

import com.example.demo.Model.BookingEntity;
import com.example.demo.Repository.BookingRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class BookingDAO {
    private final BookingRepository repository;

    public BookingDAO(BookingRepository repository) {
        this.repository = repository;
    }

    public BookingEntity save(BookingEntity booking) {
        return repository.save(booking);
    }

    public List<BookingEntity> findAll() {
        return repository.findAll();
    }

    public Optional<BookingEntity> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<BookingEntity> findByCustomer(String name) {
        return repository.findByCustomerNameIgnoreCase(name);
    }

    public List<BookingEntity> findByStatus(String status) {
        return repository.findByBookingStatusIgnoreCase(status);
    }

    public List<BookingEntity> findByRoom(String roomNumber) {
        return repository.findByRoomNumber(roomNumber);
    }
}

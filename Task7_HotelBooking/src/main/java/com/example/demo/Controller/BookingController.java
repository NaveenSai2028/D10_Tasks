package com.example.demo.Controller;

import com.example.demo.Model.BookingEntity;
import com.example.demo.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody BookingEntity booking) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.createBooking(booking));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<BookingEntity> getAll() {
        return service.getAllBookings();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.getBookingById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody BookingEntity booking) {
        try {
            return ResponseEntity.ok(service.updateBooking(id, booking));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        try {
            service.deleteBooking(id);
            return ResponseEntity.ok("Booking deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/customer/{name}")
    public List<BookingEntity> getByCustomer(@PathVariable String name) {
        return service.getByCustomer(name);
    }

    @GetMapping("/status/{status}")
    public List<BookingEntity> getByStatus(@PathVariable String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/room/{roomNumber}")
    public List<BookingEntity> getByRoom(@PathVariable String roomNumber) {
        return service.getByRoom(roomNumber);
    }
}

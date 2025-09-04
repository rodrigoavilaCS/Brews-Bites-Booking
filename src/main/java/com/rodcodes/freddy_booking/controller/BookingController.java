package com.rodcodes.freddy_booking.controller;

import com.rodcodes.freddy_booking.model.Booking;
import com.rodcodes.freddy_booking.model.Service;
import com.rodcodes.freddy_booking.model.EmailDetails;
import com.rodcodes.freddy_booking.repository.BookingRepository;
import com.rodcodes.freddy_booking.repository.ServiceRepository;
import com.rodcodes.freddy_booking.repository.EmailRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private EmailRepository emailRepository;

    // Get all bookings
    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingRepository.findAll());
    }

    // Create a new booking
    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
        // Ensure services exist and are attached properly
        List<Service> validServices = serviceRepository.findAllById(
            booking.getSelectedServices().stream().map(Service::getId).toList()
        );
        booking.setSelectedServices(validServices);
        Booking savedBooking = bookingRepository.save(booking);

        //Create the email details
        EmailDetails emailDetails = new EmailDetails();
        emailDetails.setRecipient(booking.getEmail());
        emailDetails.setSubject("Booking Confirmation");
        emailDetails.setMsgBody("Dear " + booking.getFirstName() + " " + booking.getLastName() + ",\n\n" +
                "Thank you for your booking! Here are your booking details:\n\n" +
                "Date & Time: " + booking.getServiceDateTime() + "\n" +
                "Location: " + booking.getLocationAddress() + "\n" +
                "Services: " + booking.getSelectedServices().stream()
                    .map(Service::getName)
                    .reduce((s1, s2) -> s1 + ", " + s2).orElse("None") + "\n\n" +
                "We look forward to serving you!\n\n" +
                "Best regards,\n" +
                "Freddy White's Bartending and Charcuterie");
        
        // Send the email
        System.out.println("Email Status: " + emailRepository.sendSimpleMail(emailDetails));

        return ResponseEntity.status(HttpStatus.CREATED).body(savedBooking);
    }

    // Get a booking by ID
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        Optional<Booking> booking = bookingRepository.findById(id);
        return booking.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Delete a booking
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        if (bookingRepository.existsById(id)) {
            bookingRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
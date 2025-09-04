package com.rodcodes.freddy_booking;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.rodcodes.freddy_booking.repository.BookingRepository;

@SpringBootApplication
public class FreddyBookingApplication implements CommandLineRunner{

	@Autowired
	BookingRepository bookingRepository;

	public static void main(String[] args) {
		SpringApplication.run(FreddyBookingApplication.class, args);
	}

	@Override
    public void run(String... args) {
        bookingRepository.deleteExpiredBookings();
    }
}

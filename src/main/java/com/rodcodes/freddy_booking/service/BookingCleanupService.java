package com.rodcodes.freddy_booking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import com.rodcodes.freddy_booking.repository.BookingRepository;


@Service
public class BookingCleanupService {
    @Autowired
    private BookingRepository bookingRepository;

    @Scheduled(cron = "0 0 * * * ?")// every hour 
    public void cleanupExpired() {
        bookingRepository.deleteExpiredBookings();
    }
}

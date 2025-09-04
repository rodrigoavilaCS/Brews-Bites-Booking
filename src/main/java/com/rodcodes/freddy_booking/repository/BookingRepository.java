package com.rodcodes.freddy_booking.repository;

import com.rodcodes.freddy_booking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    @Modifying
    @Transactional
    @Query("DELETE FROM Booking b WHERE b.serviceDateTime < CURRENT_TIMESTAMP")
    void deleteExpiredBookings();
}
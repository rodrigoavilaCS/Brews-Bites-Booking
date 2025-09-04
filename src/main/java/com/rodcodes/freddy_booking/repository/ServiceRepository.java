package com.rodcodes.freddy_booking.repository;

import com.rodcodes.freddy_booking.model.Service;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<Service, Long> {}

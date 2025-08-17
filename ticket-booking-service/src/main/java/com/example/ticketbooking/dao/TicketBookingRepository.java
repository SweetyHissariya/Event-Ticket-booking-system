package com.example.ticketbooking.dao;

import com.example.ticketbooking.entity.TicketBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface TicketBookingRepository extends JpaRepository<TicketBooking, Integer> {
}

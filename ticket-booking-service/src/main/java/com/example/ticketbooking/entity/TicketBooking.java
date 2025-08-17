package com.example.ticketbooking.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Cleanup;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class TicketBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="ticket_id")
     private Integer  id;
    private int fare;
    private int numberOfSeatsBooked;
    private String eventName;


    public TicketBooking(Integer id, String eventName, int numberOfSeatsBooked, int fare) {
         this.id=id;
         this.fare=fare;
         this.numberOfSeatsBooked=numberOfSeatsBooked;
         this.eventName=eventName;
    }
}

package com.example.dptb.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class BookingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long eventId;
    private int seatsBooked;
    private double totalPrice;
    private LocalDateTime bookingTime;

    public BookingEntity() {}

    public BookingEntity(Long userId, Long eventId, int seatsBooked, double totalPrice) {
        this.userId = userId;
        this.eventId = eventId;
        this.seatsBooked = seatsBooked;
        this.totalPrice = totalPrice;
        this.bookingTime = LocalDateTime.now();
    }

    public Long getId() { 
        return id; 
    }


    public Long getUserId() 
    { return userId; 

    }
    public void setUserId(Long userId) { 
        this.userId = userId; 
    }


    public Long getEventId() { 
        return eventId; 
    }
    public void setEventId(Long eventId) { 
        this.eventId = eventId; 
    }

    
    public int getSeatsBooked() { 
        return seatsBooked; 
    }
    public void setSeatsBooked(int seatsBooked) { 
        this.seatsBooked = seatsBooked; 
    }

    public double getTotalPrice() { 
        return totalPrice; 
    }
    public void setTotalPrice(double totalPrice) { 
        this.totalPrice = totalPrice; 
    }

    public LocalDateTime getBookingTime() { 
        return bookingTime; 
    }
}
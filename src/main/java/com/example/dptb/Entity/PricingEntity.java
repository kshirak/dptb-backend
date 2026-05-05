package com.example.dptb.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pricing")
public class PricingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long eventId;
    private double oldPrice;
    private double newPrice;
    private String reason;
    private LocalDateTime timestamp;

    public PricingEntity() {

    }

    public PricingEntity(Long eventId, double oldPrice, double newPrice, String reason) {
        this.eventId = eventId;
        this.oldPrice = oldPrice;
        this.newPrice = newPrice;
        this.reason = reason;
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() { 
        return id; 
    }

    public Long getEventId() { 
        return eventId; 
    }
    public void setEventId(Long eventId) { 
        this.eventId = eventId; 
    }

    public double getOldPrice() { 
        return oldPrice; 
    }
    public void setOldPrice(double oldPrice) { 
        this.oldPrice = oldPrice; 
    }

    public double getNewPrice() { 
        return newPrice; 
    }
    public void setNewPrice(double newPrice) { 
        this.newPrice = newPrice; 
    }

    public String getReason() { 
        return reason; }
    public void setReason(String reason) { 
        this.reason = reason; 
    }

    public LocalDateTime getTimestamp() { 
        return timestamp; 
    }
}
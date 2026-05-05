package com.example.dptb.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class PaymentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bookingId;
    private double amount;
    private String status;
    private String paymentMethod;
    private LocalDateTime paymentTime;

    public PaymentEntity() {

    }

    public PaymentEntity(Long bookingId, double amount, String status, String paymentMethod) {
        this.bookingId = bookingId;
        this.amount = amount;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.paymentTime = LocalDateTime.now();
    }

    public Long getId() { 
        return id; 
    }

    public Long getBookingId() { 
        return bookingId; 
    }
    public void setBookingId(Long bookingId) { 
        this.bookingId = bookingId; 
    }

    public double getAmount() { 
        return amount; 
    }
    public void setAmount(double amount) { 
        this.amount = amount; 
    }

    public String getStatus() { 
        return status; 
    }
    public void setStatus(String status) { 
        this.status = status; 
    }

    public String getPaymentMethod() { 
        return paymentMethod; 
    }
    public void setPaymentMethod(String paymentMethod) { 
        this.paymentMethod = paymentMethod; 
    }

    public LocalDateTime getPaymentTime() { 
        return paymentTime; 
    }
}
package com.example.dptb.Service;

import com.example.dptb.Entity.*;
import com.example.dptb.Repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private EventsRepository eventsRepository;

    @Autowired
    private PricingRepository pricingRepository;

    public BookingEntity bookTicket(Long userId, Long eventId, int seats) {

        EventsEntity event = eventsRepository.findById(eventId).orElse(null);

        if (event == null) {
            throw new RuntimeException("Event not found");
        }

        if (event.getCapacity() < seats) {
            throw new RuntimeException("Not enough seats");
        }

        double oldPrice = 100;
        double newPrice = calculatePrice(event);
        double totalPrice = newPrice * seats;

        event.setCapacity(event.getCapacity() - seats);
        eventsRepository.save(event);

        BookingEntity booking = new BookingEntity(userId, eventId, seats, totalPrice);
        bookingRepository.save(booking);

        PricingEntity pricing = new PricingEntity(eventId, oldPrice, newPrice, "Dynamic pricing");
        pricingRepository.save(pricing);

        return booking;
    }

    private double calculatePrice(EventsEntity event) {

        double price = 100;

        if (event.getCapacity() < 50) {
            price += 50;
        }

        long diff = event.getDate().getTime() - new java.util.Date().getTime();
        long daysLeft = diff / (1000 * 60 * 60 * 24);

        if (daysLeft < 5) {
            price += 30;
        }

        return price;
    }
}
package com.example.dptb.Controller;

import com.example.dptb.Entity.BookingEntity;
import com.example.dptb.Service.BookingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public BookingEntity bookTicket(@RequestParam Long userId,
                                    @RequestParam Long eventId,
                                    @RequestParam int seats) {

        return bookingService.bookTicket(userId, eventId, seats);
    }
}
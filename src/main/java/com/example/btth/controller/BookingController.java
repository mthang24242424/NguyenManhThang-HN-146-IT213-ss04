package com.example.btth.controller;

import com.example.btth.model.dto.ChatRequest;
import com.example.btth.service.BookingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/booking")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/extract")
    public String createBooking(@RequestBody ChatRequest chatRequest) {
        return bookingService.createBooking(chatRequest);
    }
}

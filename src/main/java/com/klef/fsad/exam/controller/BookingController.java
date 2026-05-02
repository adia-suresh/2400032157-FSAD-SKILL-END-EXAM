package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.entity.Booking;
import com.klef.fsad.exam.service.BookingService;

@RestController
@RequestMapping("/bookingapi")   
@CrossOrigin("*")
public class BookingController 
{
    @Autowired
    private BookingService service;

    @PostMapping("/add")
    public ResponseEntity<String> addBooking(@RequestBody Booking b) 
    {
        String output = service.addBooking(b);
        return ResponseEntity.status(201).body(output);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteBooking(@RequestParam int id)
    {
        String output = service.deleteBooking(id);
        return ResponseEntity.status(200).body(output);
    }
}
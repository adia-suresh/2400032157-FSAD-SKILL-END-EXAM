package com.klef.fsad.exam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Booking;
import com.klef.fsad.exam.repository.BookingRepository;

@Service
public class BookingServiceImpl implements BookingService   // ⭐ ADD THIS
{
    @Autowired
    private BookingRepository repository;

    public String addBooking(Booking booking) 
    {
        repository.save(booking);
        return "Booking Added Successfully";
    }

    public String deleteBooking(int bid) 
    {
        Optional<Booking> optionalbooking = repository.findById(bid);

        if(optionalbooking.isPresent())
        {
            repository.delete(optionalbooking.get());
            return "Booking Deleted Successfully"; 
        }
        else
        {
            return "Booking Id Not Found to Delete"; 
        }
    }
}
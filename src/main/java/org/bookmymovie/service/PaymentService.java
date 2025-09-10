package org.bookmymovie.service;

import org.bookmymovie.models.Booking;

public interface PaymentService {
    public Boolean processPayment(Booking booking);
} 

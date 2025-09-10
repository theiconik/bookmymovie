package org.bookmymovie.service.impl;

import org.bookmymovie.enums.PaymentStatus;
import org.bookmymovie.models.Booking;
import org.bookmymovie.service.PaymentService;

public class UPIPayment implements PaymentService {
    @Override
    public Boolean processPayment(Booking booking) {
        try {
            System.out.println("💸 Processing payment for booking " + booking.getId() + " with UPI");
            Thread.sleep(10000);
            booking.setPaymentStatus(PaymentStatus.SUCCESS);
            System.out.println("✅ Payment successful for booking " + booking.getId());
            return true;
        } catch (InterruptedException e) {
            booking.setPaymentStatus(PaymentStatus.FAILED);
            System.out.println("❌ Payment failed for booking " + booking.getId());
            return false;
        }
    }
}

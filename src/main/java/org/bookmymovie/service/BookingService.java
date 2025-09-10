package org.bookmymovie.service;

import org.bookmymovie.models.Booking;
import org.bookmymovie.models.Seat;
import org.bookmymovie.models.Show;
import org.bookmymovie.models.User;
import org.bookmymovie.enums.BookingStatus;
import org.bookmymovie.enums.PaymentStatus;
import org.bookmymovie.utils.IdentificationKeyUtils;
import org.bookmymovie.utils.PriceCalculator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class BookingService {
    private static int bookingIdCounter = 1;
    private ConcurrentHashMap<String, ReentrantLock> seatLocks;
    private PaymentService paymentService;
    
    public BookingService(PaymentService paymentService) {
        this.seatLocks = new ConcurrentHashMap<>();
        this.paymentService = paymentService;
    }
    
    public Booking bookSeats(User user, Show show, List<Seat> seatsToBook) {
        List<ReentrantLock> locksAcquired = new ArrayList<>();
        
        try {
            // Generate sorted unique keys for each seat in the show to prevent deadlock
            List<String> seatKeys = IdentificationKeyUtils.generateSortedSeatLockKeys(show, seatsToBook);
            
            // Acquire locks for all seats in order to prevent deadlock
            for (String seatKey : seatKeys) {
                ReentrantLock lock = seatLocks.computeIfAbsent(seatKey, k -> new ReentrantLock());
                lock.lock();
                locksAcquired.add(lock);
            }
            
            // Check if all seats are available
            for (Seat seat : seatsToBook) {
                Boolean isBooked = show.getSeatMap().get(seat);
                if (isBooked != null && isBooked) {
                    throw new RuntimeException("❌ Seat " + seat.getSeatNumber() + " is already booked!");
                }
            }
            
            // Mark seats as booked
            for (Seat seat : seatsToBook) {
                show.getSeatMap().put(seat, true);
            }
            
            // Create booking
            Booking booking = new Booking(bookingIdCounter++, user, show.getId(), 
                                        Integer.parseInt(show.getTheaterId()), seatsToBook);
            booking.setStartTime(LocalDateTime.now());
            booking.setPaymentStatus(PaymentStatus.PENDING);
            booking.setBookingStatus(BookingStatus.PENDING);
            
            // Calculate amount using PriceCalculator utility
            double totalAmount = PriceCalculator.calculateTotalAmount(seatsToBook);
            booking.setAmount(totalAmount);
            
            System.out.println("Total Amount: ₹" + totalAmount);
            
            // Process payment
            Boolean isPaymentSuccessful = paymentService.processPayment(booking);
            if (isPaymentSuccessful) {
                booking.setBookingStatus(BookingStatus.CONFIRMED);
                // Save booking
                user.addBooking(booking);
                System.out.println("✅ Booking successful! Booking ID: " + booking.getId());
            } else {
                booking.setBookingStatus(BookingStatus.FAILED);
                System.out.println("❌ Booking failed! Booking ID: " + booking.getId());
            }
            
            return booking;
            
        } finally {
            // Release all acquired locks
            for (ReentrantLock lock : locksAcquired) {
                lock.unlock();
            }
        }
    }
    
    public List<Booking> getBookingsByUser(User user) {
        return user.getBookings();
    }
}

package org.bookmymovie.models;

import java.time.LocalDateTime;
import java.util.List;

import org.bookmymovie.enums.PaymentStatus;
import org.bookmymovie.enums.BookingStatus;

public class Booking {
    private int id;
    private User user;
    private int showId;
    private int theaterId;
    private List<Seat> seatsBooked;
    private double amount;
    private PaymentStatus paymentStatus;
    private BookingStatus bookingStatus;
    private LocalDateTime startTime;

    public Booking(int id, User user, int showId, int theaterId, List<Seat> seatsBooked) {
        this.id = id;
        this.user = user;
        this.showId = showId;
        this.theaterId = theaterId;
        this.seatsBooked = seatsBooked;
        this.bookingStatus = BookingStatus.PENDING;
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }
    
    public int getShowId() {
        return showId;
    }

    public int getTheaterId() {
        return theaterId;
    }
    
    public List<Seat> getSeatsBooked() {
        return seatsBooked;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }
    
    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public void setShowId(int showId) {
        this.showId = showId;
    }
    
    public void setTheaterId(int theaterId) {
        this.theaterId = theaterId;
    }
    
    public void setSeatsBooked(List<Seat> seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}

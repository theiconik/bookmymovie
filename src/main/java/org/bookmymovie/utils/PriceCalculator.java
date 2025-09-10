package org.bookmymovie.utils;

import org.bookmymovie.models.Seat;
import org.bookmymovie.enums.SeatType;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class PriceCalculator {
    
    // Price mapping for different seat types
    private static final Map<SeatType, Double> SEAT_PRICES = new HashMap<>();
    
    static {
        SEAT_PRICES.put(SeatType.SILVER, 150.0);
        SEAT_PRICES.put(SeatType.GOLD, 200.0);
        SEAT_PRICES.put(SeatType.PLATINUM, 300.0);
    }
    
    /**
     * Calculates the total amount for a list of seats
     * @param seats List of seats to calculate price for
     * @return Total amount
     */
    public static double calculateTotalAmount(List<Seat> seats) {
        double total = 0.0;
        for (Seat seat : seats) {
            total += getSeatPrice(seat.getSeatType());
        }
        return total;
    }
    
    /**
     * Gets the price for a specific seat type
     * @param seatType The seat type
     * @return Price for the seat type
     */
    public static double getSeatPrice(SeatType seatType) {
        return SEAT_PRICES.getOrDefault(seatType, 0.0);
    }
}
package org.bookmymovie.utils;

import org.bookmymovie.models.Seat;
import org.bookmymovie.models.Show;

import java.util.ArrayList;
import java.util.List;

public class IdentificationKeyUtils {
    
    /**
     * Generates a unique lock key for a seat in a specific show
     * @param showId The show ID
     * @param seatNumber The seat number
     * @return A unique lock key string
     */
    public static String generateSeatLockKey(int showId, String seatNumber) {
        return showId + "_" + seatNumber;
    }
    
    /**
     * Generates lock keys for multiple seats in a show
     * @param show The show
     * @param seats List of seats
     * @return List of unique lock keys
     */
    public static List<String> generateSeatLockKeys(Show show, List<Seat> seats) {
        List<String> seatKeys = new ArrayList<>();
        for (Seat seat : seats) {
            String seatKey = generateSeatLockKey(show.getId(), seat.getSeatNumber());
            seatKeys.add(seatKey);
        }
        return seatKeys;
    }
    
    /**
     * Generates sorted lock keys to prevent deadlock
     * @param show The show
     * @param seats List of seats
     * @return Sorted list of unique lock keys
     */
    public static List<String> generateSortedSeatLockKeys(Show show, List<Seat> seats) {
        List<String> seatKeys = generateSeatLockKeys(show, seats);
        seatKeys.sort(String::compareTo);
        return seatKeys;
    }
}
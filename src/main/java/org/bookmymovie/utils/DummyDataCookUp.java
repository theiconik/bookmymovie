package org.bookmymovie.utils;

import org.bookmymovie.models.Theater;
import org.bookmymovie.models.Show;
import org.bookmymovie.models.Movie;
import org.bookmymovie.models.Seat;
import org.bookmymovie.enums.City;
import org.bookmymovie.enums.SeatType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

public class DummyDataCookUp {
    private static int theaterIdCounter = 1;
    private static int showIdCounter = 1;
    private static int movieIdCounter = 1;
    
    public static List<Theater> createDummyTheaters() {
        List<Theater> theaters = new ArrayList<>();
        
        // Create movies
        Movie movie1 = new Movie(movieIdCounter++, "Avengers: Endgame", "Action", "English", "3h 1m", "2023-04-26");
        Movie movie2 = new Movie(movieIdCounter++, "RRR", "Action/Drama", "Hindi", "3h 7m", "2022-03-25");
        Movie movie3 = new Movie(movieIdCounter++, "Spider-Man: No Way Home", "Action", "English", "2h 28m", "2021-12-17");
        
        // Create theaters for each city
        for (City city : City.values()) {
            for (int i = 1; i <= 3; i++) {
                String theaterName = city.name() + " Cinema " + i;
                Theater theater = new Theater(theaterIdCounter++, theaterName, city);
                
                // Add shows to each theater
                addShowsToTheater(theater, movie1, movie2, movie3);
                
                theaters.add(theater);
            }
        }
        
        return theaters;
    }
    
    private static void addShowsToTheater(Theater theater, Movie... movies) {
        LocalDateTime baseTime = LocalDateTime.now().plusHours(2);
        
        for (int i = 0; i < movies.length; i++) {
            Movie movie = movies[i];
            LocalDateTime showTime = baseTime.plusHours(i * 4); // 4 hours gap between shows
            LocalDateTime endTime = showTime.plusHours(3);
            
            Show show = new Show(showIdCounter++, movie, String.valueOf(theater.getId()), 
                               showTime, endTime);
            
            // Initialize seats for the show
            initializeSeatsForShow(show);
            
            theater.addShow(show);
        }
    }
    
    private static void initializeSeatsForShow(Show show) {
        HashMap<Seat, Boolean> seatMap = new HashMap<>();
        
        // Create seats: 5 rows, 10 seats per row
        for (int row = 1; row <= 5; row++) {
            for (int seatNum = 1; seatNum <= 10; seatNum++) {
                String seatNumber = (char)('A' + row - 1) + String.valueOf(seatNum);
                SeatType seatType;
                
                // First 2 rows are SILVER, next 2 are GOLD, last row is PLATINUM
                if (row <= 2) {
                    seatType = SeatType.SILVER;
                } else if (row <= 4) {
                    seatType = SeatType.GOLD;
                } else {
                    seatType = SeatType.PLATINUM;
                }
                
                Seat seat = new Seat(seatNumber, seatType);
                seatMap.put(seat, false); // false means available
            }
        }
        
        show.setSeatMap(seatMap);
    }
}

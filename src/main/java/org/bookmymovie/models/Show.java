package org.bookmymovie.models;

import java.time.LocalDateTime;
import java.util.HashMap;

public class Show {
    private int id;
    private Movie movie;
    private String theaterId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private HashMap<Seat, Boolean> seatMap;

    public Show(int id, Movie movie, String theaterId, LocalDateTime startTime, LocalDateTime endTime) {
        this.id = id;
        this.movie = movie;
        this.theaterId = theaterId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.seatMap = new HashMap<>();
    }
    
    public int getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }
    
    public String getTheaterId() {
        return theaterId;
    }
    
    public LocalDateTime getStartTime() {
        return startTime;
    }
    
    public LocalDateTime getEndTime() {
        return endTime;
    }
    
    public HashMap<Seat, Boolean> getSeatMap() {
        return seatMap;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public void setMovie(Movie movie) {
        this.movie = movie;
    }
    
    public void setTheaterId(String theaterId) {
        this.theaterId = theaterId;
    }
    
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
    
    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public void setSeatMap(HashMap<Seat, Boolean> seatMap) {
        this.seatMap = seatMap;
    }
}

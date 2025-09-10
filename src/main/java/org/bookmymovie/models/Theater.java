package org.bookmymovie.models;

import java.util.ArrayList;
import java.util.List;

import org.bookmymovie.enums.City;

public class Theater {
    private int id;
    private String name;
    private City city;
    private List<Show> shows;

    public Theater(int id, String name, City city) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.shows = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    
    public City getCity() {
        return city;
    }

    public List<Show> getShows() {
        return shows;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public void setCity(City city) {
        this.city = city;
    }

    public void addShow(Show show) {
        this.shows.add(show);
    }
}

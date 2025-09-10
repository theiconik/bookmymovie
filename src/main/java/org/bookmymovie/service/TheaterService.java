package org.bookmymovie.service;

import org.bookmymovie.models.Theater;
import org.bookmymovie.enums.City;
import org.bookmymovie.utils.DummyDataCookUp;

import java.util.ArrayList;
import java.util.List;

public class TheaterService {
    private List<Theater> theaters;
    
    public TheaterService() {
        this.theaters = DummyDataCookUp.createDummyTheaters();
    }
    
    public List<Theater> getAllTheaters() {
        return new ArrayList<>(theaters);
    }
    
    public List<Theater> getTheatersByCity(City city) {
        List<Theater> cityTheaters = new ArrayList<>();
        for (Theater theater : theaters) {
            if (theater.getCity() == city) {
                cityTheaters.add(theater);
            }
        }
        return cityTheaters;
    }
    
    public Theater getTheaterById(int theaterId) {
        for (Theater theater : theaters) {
            if (theater.getId() == theaterId) {
                return theater;
            }
        }
        return null;
    }
}

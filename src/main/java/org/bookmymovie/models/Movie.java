package org.bookmymovie.models;

public class Movie {
    private int id;
    private String title;
    private String genre;
    private String language;
    private String duration;
    private String releaseDate;

    public Movie(int id, String title, String genre, String language, String duration, String releaseDate) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.language = language;
        this.duration = duration;
        this.releaseDate = releaseDate;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
    
    public String getGenre() {
        return genre;
    }

    public String getLanguage() {
        return language;
    }
    
    public String getDuration() {
        return duration;
    }

    public String getReleaseDate() {
        return releaseDate;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
    
    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }
}

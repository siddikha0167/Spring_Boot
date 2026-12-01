package com.example.D9.Model;

public class Movie {
    private int movieID;
    private String movieName;
    private String director;
    private String genre;
    private double rating;

    public Movie() {}

    public Movie(int movieID, String movieName, String director, String genre, double rating) {
        this.movieID = movieID;
        this.movieName = movieName;
        this.director = director;
        this.genre = genre;
        this.rating = rating;
    }

    public int getMovieID() {
        return movieID;
    }

    public void setMovieID(int movieID) {
        this.movieID = movieID;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Movie ID: " + movieID + ", Movie Name: " + movieName +
               ", Director: " + director + ", Genre: " + genre +
               ", Rating: " + rating;
    }
}
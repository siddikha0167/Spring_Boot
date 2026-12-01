package com.example.D9.Controller;

import java.util.ArrayList;
import com.example.D9.Model.Movie;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movies")
public class MovieController {

    ArrayList<Movie> movies = new ArrayList<>();

    @GetMapping
    public ArrayList<Movie> getAllMovies() {
        return movies;
    }

    @GetMapping("/{id}")
    public String getMovieById(@PathVariable int id) {
        for (Movie m : movies) {
            if (m.getMovieID() == id) {
                return m.toString();
            }
        }
        return "Movie ID not found!";
    }

    @GetMapping("/search")
    public ArrayList<Movie> searchByGenre(@RequestParam String genre) {
        ArrayList<Movie> result = new ArrayList<>();
        for (Movie m : movies) {
            if (m.getGenre().equalsIgnoreCase(genre)) {
                result.add(m);
            }
        }
        return result;
    }

    @PostMapping
    public String addMovie(@RequestBody Movie movie) {
        movies.add(movie);
        return "Movie Added Successfully!";
    }

    @PutMapping("/{id}")
    public String updateMovie(@PathVariable int id, @RequestBody Movie movie) {
        for (Movie m : movies) {
            if (m.getMovieID() == id) {
                m.setMovieName(movie.getMovieName());
                m.setDirector(movie.getDirector());
                m.setGenre(movie.getGenre());
                m.setRating(movie.getRating());
                return "Movie Updated Successfully!";
            }
        }
        return "Movie ID not found!";
    }

    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable int id) {
        for (Movie m : movies) {
            if (m.getMovieID() == id) {
                movies.remove(m);
                return "Movie Deleted Successfully!";
            }
        }
        return "Movie ID not found!";
    }
}
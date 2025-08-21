package com.example.MovieReview.controller;

import com.example.MovieReview.model.Movie;
import com.example.MovieReview.service.MovieService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/movies")
@CrossOrigin(origins = "http://localhost:5173")
public class MovieController
{
    @Autowired
    private MovieService movieService;

    @GetMapping
    public List<Movie> allMovies()
    {
        return movieService.getAllMovies();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Movie>>  getMovie(@PathVariable String id)
    {
       return new ResponseEntity<Optional<Movie>>(movieService.getMovie(id),HttpStatus.OK) ;
    }

}

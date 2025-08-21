package com.example.MovieReview.service;

import com.example.MovieReview.model.Movie;
import com.example.MovieReview.repository.MovieRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService
{
    @Autowired
    private MovieRepository movieRepository;

    public List<Movie> getAllMovies() {
       return movieRepository.findAll();
    }


    public Optional<Movie> getMovie(String id) {
      return  movieRepository.findByImdbId(id);
    }
}

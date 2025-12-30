package com.hibernatelearn.tutorial.service;

import com.hibernatelearn.tutorial.domain.Movie;
import com.hibernatelearn.tutorial.repository.MovieRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Transactional
    public void updateDescription(Long id, String description) {
        Movie movie = movieRepository.findById(id);
        movie.setDescription(description);
    }

    @Transactional
    public List<Movie> addMovieThenGetAll() {
        Movie movie = new Movie();
        movie.setName("Fight Club");
        movieRepository.persist(movie);
        return movieRepository.getAllMovies();
    }
}

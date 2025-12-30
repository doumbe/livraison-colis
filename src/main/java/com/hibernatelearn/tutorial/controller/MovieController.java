package com.hibernatelearn.tutorial.controller;

import com.hibernatelearn.tutorial.domain.Movie;
import com.hibernatelearn.tutorial.repository.MovieRepository;
import org.hibernate.Hibernate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/movie")
public class MovieController {

    private static final Logger LOGGER = LoggerFactory.getLogger(MovieController.class);

    @Autowired
    private MovieRepository movieRepository;

    @PostMapping("/")
    public Movie createMovie(@RequestBody Movie movie) {
        return movieRepository.persist(movie);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movie> getAllMovies(@PathVariable("id") Long id) {
        Movie movie = movieRepository.findById(id); // On récupère le movie via son id
//        Movie proxy = movieRepository.getReference(id);
//        Movie movie = (Movie) Hibernate.unproxy(proxy);
        if (movie == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(movie);
        }
    }

    // Mettre à jour le movie via son id dans le body
    @PutMapping("/")
    public ResponseEntity<Movie> updateMovie(@RequestBody Movie movie) {

        Optional<Movie> result = movieRepository.update(movie);
                //Optional.ofNullable(movieRepository.findById(movie.getId()));
        if(result.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else  {
            return ResponseEntity.ok(result.get());
        }
    }

//    @PutMapping("/{id}")
//    public Movie updateMovie(@PathVariable Long id, @RequestBody Movie movie) {
//        movie.setId(id);
//        movie.setTitle(movie.getTitle());
//        movie.setDescription(movie.getDescription());
//        movie.setTitle(movie.getTitle());
//
//        if (movie.getId() == null || movie.getId().equals(id)) {
//            movie.setId(id);
//        }
//        if(movie.getName() == null || movie.getName().equals("")) {
//            movie.setName("Name");
//        }
//        if (movie.getTitle() == null || movie.getTitle().equals("")) {
//            movie.setTitle("Title");
//        }
//        if (movie.getDescription() == null || movie.getDescription().equals("")) {
//            movie.setDescription("Description");
//        }
//
//        return movieRepository.merge(movie);
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Movie> deleteMovie(@PathVariable("id") Long id) {
        boolean removed = movieRepository.remove(id);
        return removed ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}

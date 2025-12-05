package com.hibernatelearn.tutorial.repository;

import com.hibernatelearn.tutorial.domain.Movie;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MovieRepository {

    //private static final Logger LOGGER = (Logger) LoggerFactory.getLogger(MovieRepository.class);
    /*@PersistenceContext
    private EntityManager em; */

    @PersistenceContext
    EntityManager entityManager;

    @Transactional
    public void persist(Movie movie) {
        //entityManager.contains(movie);
        entityManager.persist(movie);
    }

    public Movie findById(long id) {
        return entityManager.find(Movie.class, id);
    }

    public List<Movie> getAllMovies() {
        throw  new UnsupportedOperationException();
    }
}

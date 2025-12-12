package com.hibernatelearn.tutorial.repository;

import com.hibernatelearn.tutorial.domain.Movie;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MovieRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(MovieRepository.class);

    @PersistenceContext
    EntityManager entityManager;

//    @Transactional
//    public void persist(Movie movie) {
//        //LOGGER.trace(String.valueOf("entityManager.contains() : " + entityManager.contains(movie)));
//        entityManager.persist(movie); // cette méthode met le movie dans la session
//        LOGGER.trace(String.valueOf("entityManager.contains() : " + entityManager.contains(movie)));
//        entityManager.detach(movie); // cette méthode détache le movie dans la session
//        LOGGER.trace(String.valueOf("entityManager.contains() : " + entityManager.contains(movie)));
//    }

    @Transactional
    public void persist(Movie movie) {
        entityManager.persist(movie); // cette méthode met le movie dans la session
    }


    // Recupère un movie (entity) via son id depuis la base de données
    @Transactional
    public Movie findById(long id) {
        Movie movie = entityManager.find(Movie.class, id);
        LOGGER.trace(String.valueOf("entityManager.contains() : " + entityManager.contains(movie)));
        return movie;
    }

    public List<Movie> getAllMovies() {
        return entityManager.createQuery("from Movie m", Movie.class).getResultList();
    }


    // Récupère tous les movies(films) depuis la base de données sous forme List<Movie>
    public List<Movie> getMovies(int page, int size) {
        return entityManager.createQuery("SELECT m FROM Movie m ORDER BY m.id", Movie.class)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Transactional
    public Movie merge(Movie movie) {
        return entityManager.merge(movie);
    }

    @Transactional
    public void remove(Long l) {
        Movie movie = entityManager.find(Movie.class, l);
        entityManager.remove(movie);
    }

//    @Transactional
//    public Movie getReference(Long l) {
//        Movie result = entityManager.getReference(Movie.class, l);
//        LOGGER.trace(String.valueOf("Movie name chargé: " + result.getName()));
//        return result;
//    }

    // LazyInitialException
    public Movie getReference(Long l) {
        return entityManager.getReference(Movie.class, l);
    }
}

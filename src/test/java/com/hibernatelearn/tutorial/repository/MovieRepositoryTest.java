package com.hibernatelearn.tutorial.repository;

import com.hibernatelearn.tutorial.config.PersistenceConfigTest;
import com.hibernatelearn.tutorial.domain.Certification;
import com.hibernatelearn.tutorial.domain.Movie;
import com.hibernatelearn.tutorial.service.MovieService;
import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {PersistenceConfigTest.class})
@SqlConfig(dataSource = "dataSourceH2", transactionManager = "transactionManager")
@Sql({"/data/data-test.sql"})
public class MovieRepositoryTest {

    private static final Logger LOGGER = LoggerFactory.getLogger(MovieRepositoryTest.class);

    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private MovieService movieService;

    @Test
    public void save_movie() {
        Movie movie = new Movie()
                .setName("Inception").setDescription("test")
                .setTitle("The Inception !")
                .setCertification(Certification.INTERDIT_MOINS_12);
        movieRepository.persist(movie);
        System.out.println("Movie saved with id: " + movie.getId());
    }

    @Test
    public void findAll() {
        Movie memento = movieRepository.findById(2L);
        assertThat(memento.getName()).as("mauvais fil récupéré").isEqualTo("Memento");
        assertThat(memento.getCertification()).
                as("le converter n'a pas fonctionné.").
                isEqualTo((Certification.INTERDIT_MOINS_12));
    }

    @Test
    public void findAll1() {
        Movie inception = movieRepository.findById(1L);
        assertThat(inception.getName()).as("mauvais fil récupéré").isEqualTo("Inception");
    }

    @Test
    public void getAll() {
        List<Movie> movies = movieRepository.getAllMovies();
        //assertThat(movies.size()).isEqualTo(2);
        assertThat(movies).as("l'ensemble des films n'a pas été récupéré").hasSize(2);
    }

    @Test
    public void merge_casSimule() {
        Movie movie = new Movie()
        .setName("Inception 2 ==========");
        System.out.println("Movie saved with id: " + movie.getId());
        //movie.setId(1L);
        Movie mergeMovie = movieRepository.merge(movie);
        assertThat(mergeMovie).as("Le nom du film n'a pas été mise à jour").isEqualTo("Inception 2");
    }

    @Test
    public void remove_casnominal() {
        movieRepository.remove(1L);
        List<Movie> movies = movieRepository.getAllMovies();
        assertThat(movies).as("le film n'a pas été supprimé ").isEqualTo(1);
    }

    @Test
    public void getReference_casNominal() {
        Movie movie = movieRepository.getReference(2L);
        assertThat(movie.getId()).as("la référence n'a pas été correctement chargée ").isEqualTo(1);
    }

    // Cas de test pour provoquer LazyInitializationException
    @Test
    public void getReference_fail() {
        Movie movie = movieRepository.getReference(1L);
        LOGGER.trace("Movie name non chargé: " + movie.getName());
        assertThat(movie.getId()).as("la référence n'a pas été correctement chargée ").isEqualTo(1);
    }

    // Cas de test qui passe
    @Test
    public void getReference_success() {
        Movie movie = movieRepository.getReference(1L);
        assertThrows(LazyInitializationException.class, () -> {
            //String name = movie.getName();
            LOGGER.trace("Movie name chargé: " + movie.getName());
            assertThat(movie.getId()).as("la référence n'a pas été correctement chargée ").isEqualTo(1);
        });
    }

}

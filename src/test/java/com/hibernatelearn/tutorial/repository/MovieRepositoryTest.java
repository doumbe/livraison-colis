package com.hibernatelearn.tutorial.repository;

import com.hibernatelearn.tutorial.config.PersistenceConfig;
import com.hibernatelearn.tutorial.domain.Movie;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {PersistenceConfig.class})
@SqlConfig(dataSource = "dataSourceH2", transactionManager = "transactionManager")
@Sql({"/data/data-test.sql"})
public class MovieRepositoryTest {
    @Autowired
    private MovieRepository movieRepository;

    @Test
    public void save_movie() {
        Movie movie = new Movie();
        movie.setName("Inception");
        movieRepository.persist(movie);
    }

    @Test
    public void findAll() {
        Movie memento = movieRepository.findById(-2L);
        assertThat(memento.getName()).as("mauvais fil récupéré").isEqualTo("Memento");
    }
}

package com.hibernatelearn.tutorial.service;

import com.hibernatelearn.tutorial.config.PersistenceConfigTest;
import com.hibernatelearn.tutorial.domain.Movie;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {PersistenceConfigTest.class})
@SqlConfig(dataSource = "dataSourceH2", transactionManager = "transactionManager")
@Sql({"/data/data-test.sql"})
public class MovieServiceTest {

    @Autowired
    private MovieService movieService;

    @Test
    public void testUpdateDescription() {
        movieService.updateDescription(2L, "Super film mais j'ai oublié le pitch");
    }

    @Test
    public void testFlushMode() throws Exception {
        List<Movie> movies = movieService.addMovieThenGetAll();
        assertThat(movies).as("on devrait récupérer les deux entités en base + celle ajoutée.").hasSize(3);
    }
}

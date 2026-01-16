package com.hibernatelearn.tutorial.domain;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "Review", schema = "hibernates" )
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long  id;

    private String Author;

    private String Content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id")
    private Movie Movie;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAuthor() {
        return Author;
    }

    public Review setAuthor(String author) {
        Author = author;
        return this;
    }

    public String getContent() {
        return Content;
    }

    public Review setContent(String content) {
        Content = content;
        return this;
    }

    public Movie getMovie() {
        return Movie;
    }

    public void setMovie(Movie movie) {
        Movie = movie;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if ((!(o instanceof Movie))) {
            return false;
        }
        Review other = (Review) o;
        if (id == null && other.getId() == null) {
            return Objects.equals(getAuthor(), other.getAuthor()) && Objects.equals(getContent(), other.getContent());
        }
        return id != null && Objects.equals(id, other.getId());

    }

    @Override
    public int hashCode() {
        //return Objects.hash(id, Author, Content);
        return 32;
    }

    @Override
    public String toString() {
        return "Review{" +
                "id=" + id +
                ", Author='" + Author + '\'' +
                ", Content='" + Content + '\'' +
                '}';
    }
}

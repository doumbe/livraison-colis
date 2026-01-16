package com.hibernatelearn.tutorial.domain;


import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "Movie", schema = "hibernates" )
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long  id;

    @Column(nullable = false)
    private String name;

    private String title;

    private String description;

    private Certification certification;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "movie")
    private List<Review> reviews;

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public Certification getCertification() {
        return certification;
    }

    // Setters normaux avec void comme type de retour
   /* public void setId(Long id) {
        this.id = id;
    }
    public void setName(String nom) {
        this.name = nom;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setCertification(Certification certification) {
        this.certification = certification;
    } */

    // Setters avec Fluent et comme l'objet Java (Movie) comme type de retour
    public Movie setName(String nom) {
        this.name = nom;
        return this;
    }
    public Movie setTitle(String title) {
        this.title = title;
        return this;
    }
    public Movie setDescription(String description) {
        this.description = description;
        return this;
    }
    public Movie setCertification(Certification certification) {
        this.certification = certification;
        return this;
    }

//    @Override
//    public boolean equals(Object o) {
//        if (o == null || getClass() != o.getClass()) return false;
//        Movie movie = (Movie) o;
//        return Objects.equals(id, movie.id) && Objects.equals(name, movie.name) && Objects.equals(title, movie.title) && Objects.equals(description, movie.description) && certification == movie.certification;
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id, name, title, description, certification);
//    }
//


    // Cas avec name comme identifiant fonctionnnel
//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) {
//            return true;
//        }
//        if ((!(obj instanceof Movie movie))) return false;
//        return Objects.equals(name, movie.name);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(name);
//    }

    // Cas ou une entité n'a pas de clé (identifiant) fonctionnnel
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Movie movie)) return false;

        if (id == null && movie.getId() == null) {
            return Objects.equals(id, movie.id)
                    && Objects.equals(name, movie.name)
                    && Objects.equals(title, movie.title)
                    && Objects.equals(description, movie.description)
                    && certification == movie.certification;
        }
        return id != null && Objects.equals(id, movie.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(31);
    }

    @Override
    public String toString() {
        return "Movie [id=" + id + ", name=" + name + ", title=" + title + ", description=" + description + ", certification=" + certification + "]";
    }
}

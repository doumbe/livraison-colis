package com.hibernatelearn.tutorial.domain;


import jakarta.persistence.*;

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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String nom) {
        this.name = nom;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Certification getCertification() {
        return certification;
    }
    public void setCertification(Certification certification) {
        this.certification = certification;
    }
}

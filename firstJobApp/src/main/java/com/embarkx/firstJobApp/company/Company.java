package com.embarkx.firstJobApp.company;

import com.embarkx.firstJobApp.job.Job;
import com.embarkx.firstJobApp.review.Review;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String Name;
    private String description;

    @JsonIgnore
    @OneToMany(mappedBy = "company")
    private List<Job> jobs;

    @JsonIgnore
    @OneToMany(mappedBy = "company")
    private List<Review> reviews;

    public Company() {
    }

    public Company(Long id, String name, String description, List<Job> jobs) {
        Id = id;
        Name = name;
        this.description = description;
        this.jobs = jobs;
    }
}
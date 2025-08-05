package com.projects.Quote1.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
public class Tag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToMany(mappedBy = "tags")
    private Set<Quote> quotes = new HashSet<>();

    public Tag() {}

    public Tag(String name, Set<Quote> quotes) {
        this.name = name;
        this.quotes = quotes;
    }
}

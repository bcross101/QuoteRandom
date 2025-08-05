package com.projects.Quote1.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
public class Quote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String text;
    private String authorFirstName;
    private String authorLastName;

    @ManyToMany
    @JoinTable(
            name = "quote_tag",
            joinColumns = @JoinColumn(name = "quote_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private Set<Tag> tags = new HashSet<>();


    public Quote() {}

    public Quote(String authorLastName, String authorFirstName, String text, Set<Tag> tags) {
        this.authorLastName = authorLastName;
        this.authorFirstName = authorFirstName;
        this.text = text;
        this.tags = tags;
    }
}

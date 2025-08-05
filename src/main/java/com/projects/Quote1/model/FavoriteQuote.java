package com.projects.Quote1.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.web.bind.annotation.GetMapping;

@Entity
@Data
public class FavoriteQuote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String text;
    private String authorFirstName;
    private String authorLastName;

    public FavoriteQuote() {}

    public FavoriteQuote(String text, String authorFirstName, String authorLastName) {
        this.text = text;
        this.authorFirstName = authorFirstName;
        this.authorLastName = authorLastName;
    }
}

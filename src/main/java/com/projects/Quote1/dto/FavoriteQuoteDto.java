package com.projects.Quote1.dto;

import lombok.Data;

@Data
public class FavoriteQuoteDto {
    private String text;
    private String authorFirstName;
    private String authorLastName;

    public FavoriteQuoteDto() {}

    public FavoriteQuoteDto(String text, String authorFirstNameName, String authorLastName) {
        this.text = text;
        this.authorFirstName = authorFirstNameName;
        this.authorLastName = authorLastName;
    }
}

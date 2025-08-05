package com.projects.Quote1.dto;

import lombok.Data;

@Data
public class RandomQuoteDto {
    private String text;
    private String authorFirstName;
    private String authorLastName;

    public RandomQuoteDto(String text, String authorFirstName, String authorLastName) {
        this.text = text;
        this.authorFirstName = authorFirstName;
        this.authorLastName = authorLastName;
    }




}

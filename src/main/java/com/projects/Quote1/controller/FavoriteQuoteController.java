package com.projects.Quote1.controller;

import com.projects.Quote1.model.FavoriteQuote;
import com.projects.Quote1.service.FavoriteQuoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/quotes/favorite")
public class FavoriteQuoteController {

    private FavoriteQuoteService favoriteQuoteService;

    public FavoriteQuoteController (FavoriteQuoteService favoriteQuoteService) {
        this.favoriteQuoteService = favoriteQuoteService;
    }

    @PostMapping
    public ResponseEntity<FavoriteQuote> addFavoriteQuote(@RequestBody FavoriteQuote quote) {
        return ResponseEntity.ok(favoriteQuoteService.addFavoriteQuote(quote));
    }

    @GetMapping
    public ResponseEntity<List<FavoriteQuote>> seeFavoriteQuotes() {
        return ResponseEntity.ok(favoriteQuoteService.getFavoriteQuotes());
    }
}

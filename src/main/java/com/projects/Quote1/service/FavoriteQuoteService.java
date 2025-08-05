package com.projects.Quote1.service;

import com.projects.Quote1.model.FavoriteQuote;
import com.projects.Quote1.repository.FavoriteQuoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteQuoteService {

    private FavoriteQuoteRepository favoriteQuoteRepository;

    public FavoriteQuoteService(FavoriteQuoteRepository favoriteQuoteRepository) {
        this.favoriteQuoteRepository = favoriteQuoteRepository;
    }

    public FavoriteQuote addFavoriteQuote(FavoriteQuote quote) {
        return favoriteQuoteRepository.save(quote);
    }

    public List<FavoriteQuote> getFavoriteQuotes() {
        return favoriteQuoteRepository.findAll();
    }
}

package com.projects.Quote1.service;

import com.projects.Quote1.dto.RandomQuoteDto;
import com.projects.Quote1.model.Quote;
import com.projects.Quote1.repository.QuoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuoteService {

    private QuoteRepository quoteRepo;

    public QuoteService(QuoteRepository quoteRepo) {
        this.quoteRepo = quoteRepo;
    }

    public List<Quote> getAllQuotes() {
        return quoteRepo.findAll();

    }
    public Quote findById(Long id) {
       return quoteRepo.findById(id).orElseThrow();
    }

    public List<Quote> findByAuthorLastNameIgnoreCase(String lastName) {
        return quoteRepo.findByAuthorLastNameIgnoreCase(lastName);
    }


    public Quote addQuote(Quote quote) {
        return quoteRepo.save(quote);
    }

    public void deleteQuote(Long id) {
        Quote quote = quoteRepo.findById(id).orElseThrow();
        quoteRepo.delete(quote);
    }

    public List<Quote> getQuotesByTagName(String name) {
        return quoteRepo.findByTags_NameIgnoreCase(name);
    }

    public RandomQuoteDto getRandomQuote() {
        Quote quote = quoteRepo.findRandomQuote();
        return new RandomQuoteDto(quote.getText(), quote.getAuthorFirstName(), quote.getAuthorLastName());
    }

}

package com.projects.Quote1.controller;

import com.projects.Quote1.dto.RandomQuoteDto;
import com.projects.Quote1.model.Quote;
import com.projects.Quote1.service.QuoteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/quotes")
public class QuoteController {

    private QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @GetMapping
    public ResponseEntity<List<Quote>> getAllQuotes() {
        return ResponseEntity.ok(quoteService.getAllQuotes());
    }

    @GetMapping("/author/{lastName}")
    public ResponseEntity<List<Quote>> getQuotesByLastName(@PathVariable("lastName") String lastName) {
        return ResponseEntity.ok(quoteService.findByAuthorLastNameIgnoreCase(lastName));
    }

    @GetMapping("/{tagName}")
    public ResponseEntity<List<Quote>> getQuotesByTagName(@PathVariable("tagName") String tagName) {
        return ResponseEntity.ok(quoteService.getQuotesByTagName(tagName));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Quote> getQuoteById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(quoteService.findById(id));
    }

    @GetMapping("/random")
    public ResponseEntity<RandomQuoteDto> getRandomQuote() {
        return ResponseEntity.ok(quoteService.getRandomQuote());
    }

    @PostMapping
    public ResponseEntity<Quote> addQuote(@RequestBody Quote quote) {
        Quote saved = quoteService.addQuote(quote);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<Quote> deleteQuote(@PathVariable("id") Long id) {
        quoteService.deleteQuote(id);
        return ResponseEntity.noContent().build();
    }

}

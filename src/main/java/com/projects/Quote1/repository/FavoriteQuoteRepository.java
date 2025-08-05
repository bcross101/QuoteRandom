package com.projects.Quote1.repository;

import com.projects.Quote1.model.FavoriteQuote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FavoriteQuoteRepository extends JpaRepository<FavoriteQuote, Long> {
}

package com.localdev.listing_service.repository;

import com.localdev.listing_service.model.Listing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ListingRepository extends JpaRepository<Listing, Long> {
    @Query(value = """
            SELECT * FROM listings
            WHERE embedding IS NOT NULL
            ORDER BY embedding <-> CAST(:embedding AS vector)
            LIMIT 5
            """, nativeQuery = true)
    List<Listing> semanticSearch(@Param("embedding") String embedding);

    @Modifying
    @Query(value = """
            UPDATE listings
            SET embedding = CAST(:embedding AS vector)
            WHERE id = :id
            """, nativeQuery = true)
    void updateEmbedding(@Param("id") Long id, @Param("embedding") String embedding);
}
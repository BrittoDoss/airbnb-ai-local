package com.localdev.listing_service.service;

import com.localdev.listing_service.client.EmbeddingClient;
import com.localdev.listing_service.model.Listing;
import com.localdev.listing_service.repository.ListingRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListingService {

    private final ListingRepository repository;
    private final EmbeddingClient embeddingClient;

    @Transactional
    public Listing create(Listing listing) {

        // 1. Save without embedding
        Listing saved = repository.save(listing);

        // 2. Generate embedding
        String text = buildEmbeddingText(saved);
        List<Double> embedding = embeddingClient.embed(text);

        String vector = toVectorString(embedding);

        // 3. Update embedding using native query
        repository.updateEmbedding(saved.getId(), vector);

        return saved;
    }

    public List<Listing> getAll() {
        return repository.findAll();
    }

    public Listing getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));
    }

    public List<Listing> semanticSearch(String query) {
        List<Double> embedding = embeddingClient.embed(query);
        String vector = toVectorString(embedding);
        return repository.semanticSearch(vector);
    }

    private String buildEmbeddingText(Listing listing) {
        return String.join(" ",
                safe(listing.getTitle()),
                safe(listing.getDescription()),
                safe(listing.getCity())
        );
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }

    private String toVectorString(List<Double> embedding) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < embedding.size(); i++) {
            sb.append(embedding.get(i));
            if (i < embedding.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
package com.localdev.listing_service.controller;

import com.localdev.listing_service.model.Listing;
import com.localdev.listing_service.service.ListingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/listings")
@RequiredArgsConstructor
public class ListingController {

    private final ListingService service;

    @PostMapping
    public Listing create(@RequestBody Listing listing) {
        return service.create(listing);
    }

    @GetMapping
    public List<Listing> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Listing getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping("/semantic-search")
    public List<Listing> semanticSearch(@RequestBody Map<String, String> request) {
        return service.semanticSearch(request.get("query"));
    }
}
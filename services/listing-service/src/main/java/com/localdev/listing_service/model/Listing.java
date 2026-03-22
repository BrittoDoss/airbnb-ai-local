package com.localdev.listing_service.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "listings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Listing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String city;
    private Double price;

    @Column(length = 2000)
    private String description;

    @JsonIgnore
    @Column(columnDefinition = "vector(768)", insertable = false, updatable = false)
    private String embedding;
}
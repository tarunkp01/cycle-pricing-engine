package com.pricing.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class PartPrice {

    @Id
    private Long id;

    @ManyToOne
    private Part part;

    private double price;

    private LocalDate effectiveFrom;
}
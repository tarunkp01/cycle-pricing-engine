package com.pricing.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Part {

    @Id
    private Long id;

    private String name;
    private String category;
}
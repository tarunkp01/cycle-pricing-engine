package com.pricing.controller;

import com.pricing.service.PricingService;
import com.pricing.model.Part;
import com.pricing.repository.PartRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class PricingController {

    @Autowired
    private PricingService service;

    @Autowired
    private PartRepository partRepository;

    // Calculate API
    @PostMapping("/calculate")
    public Map<String, Object> calculate(@RequestBody List<Long> partIds) {
        return service.calculate(partIds);
    }

    // Get all parts API
    @GetMapping("/parts")
    public List<Part> getAllParts() {
        return partRepository.findAll();
    }
}
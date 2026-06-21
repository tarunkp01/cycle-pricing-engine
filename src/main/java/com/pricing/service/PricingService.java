package com.pricing.service;

import com.pricing.model.PartPrice;
import com.pricing.repository.PartPriceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PricingService {

    @Autowired
    private PartPriceRepository repo;

    public Map<String, Object> calculate(List<Long> partIds) {

        double total = 0;
        List<Map<String, Object>> breakdown = new ArrayList<>();

        for (Long id : partIds) {

            List<PartPrice> prices = repo.findLatestPrice(id);

            if (prices.isEmpty()) continue;

            PartPrice price = prices.get(0);

            Map<String, Object> item = new HashMap<>();

            item.put("part", price.getPart().getName());

            item.put("price", price.getPrice());

            breakdown.add(item);
            total += price.getPrice();
        }

        Map<String, Object> result = new HashMap<>();
        result.put("breakdown", breakdown);
        result.put("total", total);

        return result;
    }
}
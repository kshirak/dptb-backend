package com.example.dptb.Service;

import com.example.dptb.Entity.PricingEntity;
import com.example.dptb.Repository.PricingRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PricingService {

    @Autowired
    private PricingRepository pricingRepository;

    public List<PricingEntity> getAllPricing() {
        return pricingRepository.findAll();
    }
}
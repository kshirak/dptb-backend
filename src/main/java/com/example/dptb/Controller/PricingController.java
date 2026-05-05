package com.example.dptb.Controller;

import com.example.dptb.Entity.PricingEntity;
import com.example.dptb.Service.PricingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pricing")
@CrossOrigin(origins = "http://localhost:5173")
public class PricingController {

    @Autowired
    private PricingService pricingService;

    @GetMapping
    public List<PricingEntity> getAllPricing() {
        return pricingService.getAllPricing();
    }
}
package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/StockMovement")
public class StockMovementController {
    
    @GetMapping
    public String testStockMovement(){
        return "Stock Movement Controller working";
    }
}

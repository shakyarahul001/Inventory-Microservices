package com.company.inventory_service.controller;

import com.company.inventory_service.dto.InventoryResponse;
import com.company.inventory_service.service.InventoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/add")
    public String addStock(String skuCode, Integer quantity) {
        inventoryService.addOrUpdateStock(skuCode, quantity);
        return "Stock added/updated successfully for SKU: " + skuCode;
    }

    @GetMapping("/check")
    public InventoryResponse isInStock(String skuCode, Integer quantity){
        return inventoryService.checkStock(skuCode, quantity);
    }
}

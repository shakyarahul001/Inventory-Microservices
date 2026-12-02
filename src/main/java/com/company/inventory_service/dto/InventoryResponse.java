package com.company.inventory_service.dto;

public record InventoryResponse(
        String skuCode,
        boolean InStock) {
}


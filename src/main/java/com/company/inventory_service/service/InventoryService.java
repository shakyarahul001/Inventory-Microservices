package com.company.inventory_service.service;

import com.company.inventory_service.dto.InventoryResponse;
import com.company.inventory_service.entity.Inventory;
import com.company.inventory_service.repository.InventoryRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional(readOnly = true)
    public InventoryResponse checkStock(String skucode, Integer requestQuantity){
        int availableQuantity = inventoryRepository.findBySkuCode(skucode).map(Inventory::getQuantity).orElse(0);

        boolean hasEnoughStock = availableQuantity >= requestQuantity;
        return new InventoryResponse(skucode, hasEnoughStock);
    }

    @Transactional
    public void addOrUpdateStock(String skuCode, Integer quantity){
        Inventory item = inventoryRepository.findBySkuCode(skuCode).orElse(new Inventory(skuCode , 0));
        item.setQuantity(item.getQuantity() + quantity);
        inventoryRepository.save(item);
    }
}

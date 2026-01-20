package com.tcs.repository;

import com.tcs.model.InventoryItem;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<InventoryItem, Long> {
    
    Optional<InventoryItem> findBySku(String sku);
    
    List<InventoryItem> findByNameContainingIgnoreCase(String name);
    
    List<InventoryItem> findByCategory(String category);
    
    boolean existsBySku(String sku);
}	
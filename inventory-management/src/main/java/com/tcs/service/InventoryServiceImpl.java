package com.tcs.service;

import com.tcs.model.InventoryItem;
import com.tcs.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class InventoryServiceImpl implements InventoryService {
    
    @Autowired
    private InventoryRepository repository;
    
    @Override
    public List<InventoryItem> getAllItems() {
        return repository.findAll();
    }
    
    @Override
    public Optional<InventoryItem> getItemById(Long id) {
        return repository.findById(id);
    }
    
    @Override
    public InventoryItem createItem(InventoryItem item) {
        if (repository.existsBySku(item.getSku())) {
            throw new RuntimeException("SKU already exists");
        }
        return repository.save(item);
    }
    
    @Override
    public InventoryItem updateItem(Long id, InventoryItem item) {
        InventoryItem existing = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Item not found"));
        
        existing.setName(item.getName());
        existing.setSku(item.getSku());
        existing.setQuantity(item.getQuantity());
        existing.setPrice(item.getPrice());
        existing.setDescription(item.getDescription());
        existing.setCategory(item.getCategory());
        
        return repository.save(existing);
    }
    
    @Override
    public void deleteItem(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Item not found");
        }
        repository.deleteById(id);
    }
    
    @Override
    public List<InventoryItem> searchItems(String keyword) {
        return repository.findByNameContainingIgnoreCase(keyword);
    }
}
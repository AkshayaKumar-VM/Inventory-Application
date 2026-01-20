package com.tcs.controller;

import com.tcs.model.InventoryItem;
import com.tcs.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "http://localhost:3000")
public class InventoryController {
    
    @Autowired
    private InventoryService service;
    
    @GetMapping
    public ResponseEntity<List<InventoryItem>> getAllItems() {
        return ResponseEntity.ok(service.getAllItems());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<InventoryItem> getItemById(@PathVariable Long id) {
        Optional<InventoryItem> optional = service.getItemById(id);
        
        if (optional.isPresent()) {
            InventoryItem item = optional.get();
            return ResponseEntity.ok(item);  // 200 OK
        } else {
            return ResponseEntity.notFound().build();  // 404 NOT FOUND
        }
    }
    
    @PostMapping
    public ResponseEntity<InventoryItem> createItem( @RequestBody InventoryItem item) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.createItem(item));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<InventoryItem> updateItem(
            @PathVariable Long id,
             @RequestBody InventoryItem item) {
        try {
            return ResponseEntity.ok(service.updateItem(id, item));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<InventoryItem> deleteItem(@PathVariable Long id) {
        try {
            service.deleteItem(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<InventoryItem>> searchItems(@RequestParam String keyword) {
        return ResponseEntity.ok(service.searchItems(keyword));
    }
}

package com.example.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryRepository inventoryRepository;

    // CREATE
    @PostMapping("/add")
    public InventoryItem addItem(
            @RequestParam String name,
            @RequestParam double price,
            @RequestParam int qty,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate expiry
    ) {
        InventoryItem item = new InventoryItem();
        item.setName(name);
        item.setPrice(price);
        item.setQty(qty);
        item.setExpiry(expiry);
        return inventoryRepository.save(item); 
    }

    // READ ALL
    @GetMapping("/all")
    public List<InventoryItem> getAllItems() {
        return inventoryRepository.findAll();
    }

  
    @PutMapping("/update/{id}")
    public InventoryItem updateItem(
            @PathVariable Long id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double price,
            @RequestParam(required = false) Integer qty,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate expiry
    ) {
        Optional<InventoryItem> optionalItem = inventoryRepository.findById(id);
        if (optionalItem.isPresent()) {
            InventoryItem item = optionalItem.get();
            if (name != null) item.setName(name);
            if (price != null) item.setPrice(price);
            if (qty != null) item.setQty(qty);
            if (expiry != null) item.setExpiry(expiry);
            return inventoryRepository.save(item);
        } else {
            throw new RuntimeException("Item not found with id: " + id);
        }
    }


    @DeleteMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        if (inventoryRepository.existsById(id)) {
            inventoryRepository.deleteById(id);
            return "Item deleted successfully with id: " + id;
        } else {
            return "Item not found with id: " + id;
 }
}
}
package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/alerts")
@CrossOrigin(origins = "*")
public class AlertController {

    @Autowired
    private PurchaseRepository purchaseRepository;

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private InventoryRepository inventoryRepository;  

    @GetMapping
    public List<Map<String, String>> getAlerts() {
        List<Map<String, String>> alerts = new ArrayList<>();
        Map<String, Integer> stockMap = new HashMap<>();

       
        purchaseRepository.findAll().forEach(p ->
            stockMap.put(p.getItemName(), stockMap.getOrDefault(p.getItemName(), 0) + p.getQuantityPurchased())
        );

        saleRepository.findAll().forEach(s ->
            stockMap.put(s.getItemName(), stockMap.getOrDefault(s.getItemName(), 0) - s.getQuantitySold())
        );

        
        stockMap.forEach((item, qty) -> {
            if (qty < 5) {
                int shownQty = Math.max(qty, 0);  
                alerts.add(Map.of(
                    "type", "LOW_STOCK",
                    "message", "⚠ Low Stock: " + item + " – Only " + shownQty + " left!"
                ));
            }
        });

        LocalDate today = LocalDate.now();
        LocalDate alertThreshold = today.plusDays(7);

        inventoryRepository.findAll().forEach(item -> {
            if (item.getExpiry() != null && !item.getExpiry().isAfter(alertThreshold)) {
                alerts.add(Map.of(
                    "type", "EXPIRY",
                    "message", "⏰ Expiry Alert: " + item.getName() + " stock expire!"
                ));
            }
        });

        return alerts;
    }
}

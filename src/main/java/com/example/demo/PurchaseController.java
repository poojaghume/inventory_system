package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/purchases")
public class PurchaseController {

    @Autowired
    private PurchaseRepository purchaseRepository;

    
    @PostMapping("/add")
    public Purchase addPurchase(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfPurchase,
            @RequestParam String itemName,
            @RequestParam int quantityPurchased,
            @RequestParam String supplierName
    ) {
        Purchase purchase = new Purchase(dateOfPurchase, itemName, quantityPurchased, supplierName);
        return purchaseRepository.save(purchase);
    }


    @GetMapping("/all")
    public List<Purchase> getAllPurchases() {
        return purchaseRepository.findAll();
    }


    @GetMapping("/{id}")
    public Purchase getPurchaseById(@PathVariable Long id) {
        return purchaseRepository.findById(id).orElse(null);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public Purchase updatePurchase(
            @PathVariable Long id,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfPurchase,
            @RequestParam String itemName,
            @RequestParam int quantityPurchased,
            @RequestParam String supplierName
    ) {
        Purchase purchase = purchaseRepository.findById(id).orElse(null);
        if (purchase != null) {
            purchase.setDateOfPurchase(dateOfPurchase);
            purchase.setItemName(itemName);
            purchase.setQuantityPurchased(quantityPurchased);
            purchase.setSupplierName(supplierName);
            return purchaseRepository.save(purchase);
        }
        return null;
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deletePurchase(@PathVariable Long id) {
        if (purchaseRepository.existsById(id)) {
            purchaseRepository.deleteById(id);
            return "Purchase deleted successfully";
        }
        return "Purchase not found";
}
}
package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/sales")
public class SaleController {

    @Autowired
    private SaleRepository saleRepository;

    // CREATE
    @PostMapping("/add")
    public Sale addSale(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfSale,
            @RequestParam String itemName,
            @RequestParam Integer quantitySold,
            @RequestParam(required = false) String customerName
    ) {
        Sale sale = new Sale(dateOfSale, itemName, quantitySold, customerName);
        return saleRepository.save(sale);
    }


    @GetMapping("/all")
    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }


    @GetMapping("/{id}")
    public Sale getSaleById(@PathVariable Long id) {
        return saleRepository.findById(id).orElse(null);
    }

   
    @PutMapping("/update/{id}")
public Sale updateSale(@PathVariable Long id, @RequestBody SaleDTO saleDTO) {
    Sale sale = saleRepository.findById(id).orElse(null);
    if (sale != null) {
        sale.setDateOfSale(saleDTO.getDateOfSale());
        sale.setItemName(saleDTO.getItemName());
        sale.setQuantitySold(saleDTO.getQuantitySold());
        sale.setCustomerName(saleDTO.getCustomerName());
        return saleRepository.save(sale);
    }
    return null;
}


    @DeleteMapping("/delete/{id}")
    public String deleteSale(@PathVariable Long id) {
        if (saleRepository.existsById(id)) {
            saleRepository.deleteById(id);
            return "Sale deleted successfully";
        }
        return "Sale not found";
}
}
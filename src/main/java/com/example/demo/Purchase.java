package com.example.demo;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "purchases")
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateOfPurchase;
    private String itemName;
    private int quantityPurchased;
    private String supplierName;

    public Purchase() {}

    public Purchase(LocalDate dateOfPurchase, String itemName, int quantityPurchased, String supplierName) {
        this.dateOfPurchase = dateOfPurchase;
        this.itemName = itemName;
        this.quantityPurchased = quantityPurchased;
        this.supplierName = supplierName;
    }

  
    public Long getId() 
    {
         return id;
     }
    public void setId(Long id)
     {
         this.id = id; 
    }

    public LocalDate getDateOfPurchase()
     { 
        return dateOfPurchase;
     }
    public void setDateOfPurchase(LocalDate dateOfPurchase)
     { 
        this.dateOfPurchase = dateOfPurchase;
     }

    public String getItemName()
     {
         return itemName; 
    }
    public void setItemName(String itemName)
     {
         this.itemName = itemName; 
    }

    public int getQuantityPurchased()
     { 
        return quantityPurchased;
     }
    public void setQuantityPurchased(int quantityPurchased) 
    {
         this.quantityPurchased = quantityPurchased; 
    }

    public String getSupplierName()
     {
         return supplierName; 
    }
    public void setSupplierName(String supplierName) 
    {
         this.supplierName = supplierName;
    }
}
package com.example.demo;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@Entity
@Table(name = "sales")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateOfSale;

    private String itemName;
    private Integer quantitySold;
    private String customerName;

    public Sale() {}

    public Sale(LocalDate dateOfSale, String itemName, Integer quantitySold, String customerName) {
        this.dateOfSale = dateOfSale;
        this.itemName = itemName;
        this.quantitySold = quantitySold;
        this.customerName = customerName;
    }

   
    public Long getId() 
    { 
        return id;
     }

    public LocalDate getDateOfSale()
     { 
        return dateOfSale; 
    }
    public void setDateOfSale(LocalDate dateOfSale) 
    {
         this.dateOfSale = dateOfSale; 
    }

    public String getItemName() 
    { 
        return itemName;
     }
    public void setItemName(String itemName)
     { 
        this.itemName = itemName; 
    }

    public Integer getQuantitySold() 
    { 
        return quantitySold;
    }
    public void setQuantitySold(Integer quantitySold)
     {
         this.quantitySold = quantitySold;
     }

    public String getCustomerName() 
    { 
        return customerName; 
    }
    public void setCustomerName(String customerName) 
    {
         this.customerName = customerName;
    }}

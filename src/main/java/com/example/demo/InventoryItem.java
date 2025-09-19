package com.example.demo;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "itemss")
public class InventoryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double price;
    private int qty;
    private LocalDate expiry;

    public Long getId()
     { 
        return id;
     }
    public void setId(Long id) 
    { 
        this.id = id; 
    }

    public String getName()
     { 
        return name;
     }
    public void setName(String name)
     {
         this.name = name;
     }

    public double getPrice() 
    { 
        return price;
     }
    public void setPrice(double price) 
    {
         this.price = price;
     }

    public int getQty()
     { 
        return qty;
     }
    public void setQty(int qty) 
    { 
        this.qty = qty; 
    }

    public LocalDate getExpiry() 
    {
         return expiry; 
    }
    public void setExpiry(LocalDate expiry)
     {
         this.expiry=expiry;
    }
}
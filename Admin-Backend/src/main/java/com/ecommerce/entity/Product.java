package com.ecommerce.entity;

import java.math.BigDecimal;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Entity;

@Entity
@Table(name="products")
public class Product {
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Id 
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String category;
    private Integer stock;
    private String imagepath;

    public Product()
    {

    }
    public Product(String name, String description,BigDecimal price,String category, Integer stock,String imagepath)
    {
        this.name=name;
        this.description=description;
        this.price=price;
        this.category=category;
        this.stock=stock;
        this.imagepath=imagepath;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
    public void setimagepath(String imagepath){
        this.imagepath=imagepath;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public Integer getStock() {
        return stock;
    }
    public String getimagepath(){
        return imagepath;
    }

   
     
}

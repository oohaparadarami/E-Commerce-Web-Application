package com.ecommerce.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table(name="Cart_Items")
public class CartItem {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //many cartitems belongs to one single product id 
    @ManyToOne 
    @JoinColumn (name="product_id")
    private Product product;

    //Many cartitems belongs to one single cart customer id
    @ManyToOne 
    @JoinColumn (name="cart_id")
    private Cart cart;
    private BigDecimal price;
    private Integer quantity;
    public CartItem(Long id, Product product, Cart cart, BigDecimal price, Integer quantity) {
        this.id = id;
        this.product = product;
        this.cart = cart;
        this.price = price;
        this.quantity = quantity;
    }
    public CartItem() {
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Product getProduct() {
        return product;
    }
    public void setProduct(Product product) {
        this.product = product;
    }
    public Cart getCart() {
        return cart;
    }
    public void setCart(Cart cart) {
        this.cart = cart;
    }
    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }



    
}

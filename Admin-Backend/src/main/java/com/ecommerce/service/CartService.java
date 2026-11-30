package com.ecommerce.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.Cart;
import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.Customer;
import com.ecommerce.entity.Product;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.CustomerRepository;
import com.ecommerce.repository.ProductRepository;

@Service 
public class CartService {
    @Autowired 
    private CustomerRepository customerrepository;
    @Autowired 
    private ProductRepository productrepository;
    @Autowired 
    private CartRepository cartrepository;
    @Autowired 
    private CartItemRepository cartitemrepository;
    //Adding itmes to cart
    public CartItem addtoCart(Long customerId,Long productId, Integer quantity)
    {
        if(quantity==null || quantity<=0)
        {
            throw new RuntimeException("Quantity must be greater than zero");
        }
        //find customer
        Customer customer=customerrepository.findById(customerId).orElseThrow(()->new RuntimeException("Customer not found"));
        Product product=productrepository.findById(productId).orElseThrow(()->new RuntimeException("Customer not found"));
       //check stock availability
        if(product.getStock()==null||product.getStock()<quantity)
        {
            throw new RuntimeException("Insufficient stock");
        }
        //find existing cart or create a new one
        Cart cart=cartrepository.findByCustomer(customer).orElseGet(()->{
            Cart newcart=new Cart();
            newcart.setCustomer(customer);
            return cartrepository.save(newcart);
            });
        Optional<CartItem> existingitem=cartitemrepository.findByCartAndProduct(cart,product);
        CartItem cartitem;
        if(existingitem.isPresent())
        {
            cartitem=existingitem.get();
            int updatedquantity=cartitem.getQuantity()+quantity;
            if(updatedquantity>product.getStock())
            {
                throw new RuntimeException("Insufficient stock for requested quantity");
            }
            cartitem.setQuantity(updatedquantity);
        }
        else{
            cartitem=new CartItem();
            cartitem.setCart(cart);
            cartitem.setProduct(product);
            cartitem.setQuantity(quantity);
            cartitem.setPrice(product.getPrice());
        }
        return cartitemrepository.save(cartitem);
    }
    
}

package com.ecommerce.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ecommerce.entity.OrderItems;
import com.ecommerce.repository.OrderItemsRepository;
import com.ecommerce.repository.OrdersRepository;


@Service 
public class OrderItemsService {
    private OrderItemsRepository OrderItemsRepository;
    private OrdersRepository OrdersRepository;
    //constructor dependency injection
    public OrderItemsService(OrderItemsRepository OrderItemsRepository,OrdersRepository OrdersRepository)
    {
        this.OrderItemsRepository=OrderItemsRepository;
        this.OrdersRepository=OrdersRepository;
    }
    //adding order items
    public OrderItems addOrderItems(OrderItems Item)
    {
        return OrderItemsRepository.save(Item);
    }
    //getting single items by id
    public Optional<OrderItems> getOrderItemById(Long id)
    {
        return OrderItemsRepository.findById(id);
    }
    //getting items by id
    public List<OrderItems> getItemsByOrder_Id(Long order_id)
    {
        return OrderItemsRepository.findByOrder_Id(order_id);
    }
    
    //getting all items
    public List<OrderItems> getAllOrderItems(){
        return OrderItemsRepository.findAll();
    }
    
    public OrderItems updateItemQuantity(Long id, Integer quantity)
    {
        Optional<OrderItems> optionalItem=OrderItemsRepository.findById(id);
        if(optionalItem.isPresent())
        {
            OrderItems Item=optionalItem.get();
            Item.setQuantity(quantity);
            Item.setSubtotal(Item.getPrice().multiply(BigDecimal.valueOf(quantity)));
            return OrderItemsRepository.save(Item);
        }
        throw new RuntimeException("Item not Found!!!");

    }
    public void deleteOrderItem(Long id)
    {
        OrderItemsRepository.deleteById(id);
    }
    
}

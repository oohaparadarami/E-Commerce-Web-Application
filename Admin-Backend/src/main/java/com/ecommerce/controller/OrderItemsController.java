package com.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.entity.OrderItems;
import com.ecommerce.service.OrderItemsService;

@RestController 
@RequestMapping("/api/orderitems")
public class OrderItemsController {
    @Autowired 
    private OrderItemsService orderitemsservice;
    @PostMapping("/additem")
    public OrderItems saveOrderItems(@RequestBody OrderItems orderitems)
    {
        return orderitemsservice.addOrderItems(orderitems);
    }
    @GetMapping
    public List<OrderItems> getAllItems()
    {
        return orderitemsservice.getAllOrderItems();
    }
    @GetMapping("/{id}")
    public List<OrderItems> getitemById(@PathVariable Long id)
    {
        return orderitemsservice.getItemsByOrder_Id(id);
    }
    @PutMapping ("/{id}/{quantity}")
    public OrderItems quantityupdate(@PathVariable Long id,@PathVariable Integer quantity)
    {
        return orderitemsservice.updateItemQuantity(id,quantity);
    }
    @DeleteMapping("/{id}")
    public void DeleteItemById(@PathVariable Long id)
    {
        orderitemsservice.deleteOrderItem(id);
    }
}

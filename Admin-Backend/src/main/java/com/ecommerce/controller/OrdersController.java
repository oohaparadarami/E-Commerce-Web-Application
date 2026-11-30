package com.ecommerce.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.entity.Orders;
import com.ecommerce.service.OrdersService;

@RestController 
@RequestMapping("/api/orders")
public class OrdersController {
    @Autowired 
    private OrdersService ordersservice;

    //adding orders with post mapping
    @PostMapping("/addorders")
    public Orders SaveOrders(@RequestBody Orders order)
    {
        return ordersservice.CreateOrder(order);
    }
    @GetMapping
    public List<Orders> getorders(){
        return ordersservice.getAllOders();
    }
    @GetMapping ("/{id}")
    public Optional<Orders> gettingOrderById(@PathVariable Long id)
    {
        return ordersservice.getOrderById(id);
    }
    @PutMapping("/{id}/status")
    public Orders updateOrderstatus(@PathVariable Long id, @RequestParam String status)
    {
        return ordersservice.updateOrderStatus(id,status);
    }
    @DeleteMapping("/{id}")
    public void Deleteorderbyid(@PathVariable Long id)
    {
        ordersservice.cancelOrder(id);
    }


    
}

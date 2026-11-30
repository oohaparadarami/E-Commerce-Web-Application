package com.ecommerce.service;

import java.util.List;
import java.util.Optional;

import java.lang.RuntimeException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.Orders;
import com.ecommerce.repository.OrdersRepository;

@Service 
public class OrdersService {
    @Autowired 
    private OrdersRepository ordersrepository;
    public OrdersService(OrdersRepository ordersrepository)
    {
        this.ordersrepository=ordersrepository;
    }
    public Orders CreateOrder(Orders order)
    {
        return ordersrepository.save(order);
    }
    public List<Orders> getAllOders(){
        return ordersrepository.findAll();
    }
    public Optional<Orders> getOrderById(Long id)
    {
        return ordersrepository.findById(id);
    }
    public Orders updateOrderStatus(Long id,String status)
    {
        Optional<Orders> optionalOrder=ordersrepository.findById(id);
        if(optionalOrder.isPresent())
        {
            Orders order=optionalOrder.get();
            order.setOrder_status(status);
            return ordersrepository.save(order);
        }
        throw new RuntimeException("Order not Found!!!");

    }
    public void cancelOrder(Long id)
    {
        ordersrepository.deleteById(id);
    }
    
}

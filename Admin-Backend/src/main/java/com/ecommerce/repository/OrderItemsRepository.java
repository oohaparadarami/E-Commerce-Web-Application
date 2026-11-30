package com.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.entity.OrderItems;

public interface OrderItemsRepository extends JpaRepository<OrderItems,Long> {
    //Custom method for finding order by orderid
    List<OrderItems> findByOrder_Id(Long order_id);
    
}

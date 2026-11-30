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
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.entity.Customer;
import com.ecommerce.service.CustomerService;

@RestController 
@RequestMapping("/api/customer")
public class CustomerController 
{
    @Autowired
    private CustomerService customerservice;

    // Register/add customer
    @PostMapping("/addcustomer")
    public Customer CustomerAdd (@RequestBody Customer customer)
    {
        return customerservice.AddCustomer(customer);
    }
    //get all customers
    @GetMapping
    public List<Customer> getAllCustomers()
    {
        return customerservice.GetAllCustomers();
    }

    //Get customer by id
    @GetMapping("/{id}")
    public Optional<Customer> getCustomerById(@PathVariable Long id)
    {
        return customerservice.GetCustomerById(id);
    }
    //Update customer details
    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id,@RequestBody Customer Updatedcustomer)
    {
        return customerservice.UpdateCustomerById(id,Updatedcustomer);
    }
    @DeleteMapping("/{id}")
    public void DeletingCustomer(@PathVariable Long id)
    {
        customerservice.DeleteCustomer(id);
    }
    @GetMapping("/email/{email}")
    public Customer getByEmail(@PathVariable String email)
    {
        return customerservice.GetByEmail(email);
    }

    
}

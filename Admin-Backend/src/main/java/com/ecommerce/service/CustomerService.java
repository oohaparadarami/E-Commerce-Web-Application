package com.ecommerce.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.Customer;
import com.ecommerce.repository.CustomerRepository;

@Service 
public class CustomerService {
    @Autowired 
    private CustomerRepository customerrespository;
    //Register Customer/add customer
    public Customer AddCustomer(Customer customer)
    {
        return customerrespository.save(customer);
    }
    //Get all customer details
    public List<Customer> GetAllCustomers(Customer customer)
    {
        return customerrespository.findAll();
    }
    //Get customer details by id
    public Optional<Customer> GetCustomerById(Long id)
    {
        return customerrespository.findById(id);
    }
    //Update Customer details by id
    public Customer UpdateCustomerById(Long id,Customer updatedcustomer)
    {
        Customer customer=customerrespository.findById(id).orElseThrow(()->new RuntimeException("Customer not found!!"));
        customer.setName(updatedcustomer.getName());
        customer.setEmail(updatedcustomer.getEmail());
        customer.setPassword(updatedcustomer.getPassword());
        customer.setPhonenumber(updatedcustomer.getPhonenumber());
        customer.setAddress(updatedcustomer.getAddress());
        return customerrespository.save(customer);
    }
    //Get all customer details
    public List<Customer> GetAllCustomers()
    {
        return customerrespository.findAll();
    }
    //Delete customer by id
    public void DeleteCustomer(Long id)
    {
        customerrespository.deleteById(id);
    }
    //Get Customer by email
    public Customer GetByEmail(String email)
    {
       return customerrespository.findByEmail(email).orElseThrow(()->new RuntimeException("Customer not found!!"));
    }
}

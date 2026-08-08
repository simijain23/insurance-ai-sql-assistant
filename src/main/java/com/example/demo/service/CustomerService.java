package com.example.demo.service;
import java.util.Optional;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }
    public Optional<Customer> getCustomerById(Integer id) {
        return customerRepository.findById(id);
    }
    
    public Customer updateCustomer(Integer id, Customer updatedCustomer) {

        Customer customer = customerRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Customer Not Found"));

        customer.setCustomerName(updatedCustomer.getCustomerName());
        customer.setCity(updatedCustomer.getCity());

        return customerRepository.save(customer);
    }
    public void deleteCustomer(Integer id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));

        customerRepository.deleteById(customer.getCustomerId());

    }
}
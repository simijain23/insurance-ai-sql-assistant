package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.CustomerService;
import java.util.List;
import com.example.demo.entity.Customer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Optional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
public class CustomerController {

	private final CustomerService customerService;
	public CustomerController(CustomerService customerService) {
	    this.customerService = customerService;
	}
    @GetMapping("/hello")
    public String hello() {
        return "Hello Simi! Welcome to Insurance AI SQL Assistant";
    }
    @GetMapping("/customers")
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }
    @PostMapping("/customers")
    public Customer addCustomer(@RequestBody Customer customer) {

        return customerService.addCustomer(customer);

    }
    @GetMapping("/customers/{id}")
    public Optional<Customer> getCustomerById(@PathVariable Integer id) {

        return customerService.getCustomerById(id);

    }
    @PutMapping("/customers/{id}")
    public Customer updateCustomer(@PathVariable Integer id,
                                   @RequestBody Customer customer) {

        return customerService.updateCustomer(id, customer);

    }
    @DeleteMapping("/customers/{id}")
    public void deleteCustomer(@PathVariable Integer id) {

        customerService.deleteCustomer(id);

    }
}
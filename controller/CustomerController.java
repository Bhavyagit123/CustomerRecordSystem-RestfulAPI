package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.codegnan.model.Customer;
import com.codegnan.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    private static final Logger log =
            LoggerFactory.getLogger(CustomerController.class);

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // 201
    public Customer createCustomer(@RequestBody Customer customer) {
        log.info("CustomerController:: createCustomer");
        return customerService.addCustomer(customer);
    }

    // READ BY ID
    @GetMapping("/{customerId}")
    public Customer fetchCustomer(@PathVariable Integer customerId) {
        log.info("CustomerController:: fetchCustomer {}", customerId);
        return customerService.findByCustomerId(customerId);
    }

    // READ ALL
    @GetMapping
    public List<Customer> findAllCustomers() {
        log.info("CustomerController:: fetch all customers");
        return customerService.findAllCustomers();
    }

    // UPDATE
    @PutMapping("/{customerId}")
    public Customer updateCustomer(
            @PathVariable Integer customerId,
            @RequestBody Customer customer) {
        log.info("CustomerController:: updateCustomer {}", customerId);
        return customerService.updateCustomer(customerId, customer);
    }

    // DELETE
    @DeleteMapping("/{customerId}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204
    public void deleteCustomer(@PathVariable Integer customerId) {
        log.info("CustomerController:: deleteCustomer {}", customerId);
        customerService.deleteCustomer(customerId);
    }
}

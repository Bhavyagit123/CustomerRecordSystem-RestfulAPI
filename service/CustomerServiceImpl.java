package com.codegnan.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.codegnan.model.Customer;
import com.codegnan.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Customer findByCustomerId(Integer customerId) {
        Optional<Customer> optional = customerRepository.findById(customerId);
        if (optional.isPresent()) {
            return optional.get();
        } else {
            throw new RuntimeException("Customer Not Found In DB");
        }
    }

    @Override
    public List<Customer> findAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer updateCustomer(Integer customerId, Customer customer) {
        Customer dbCustomer = findByCustomerId(customerId);
        dbCustomer.setName(customer.getName());
        dbCustomer.setEmail(customer.getEmail());
        dbCustomer.setPhone(customer.getPhone());
        return customerRepository.save(dbCustomer);
    }

    @Override
    public void deleteCustomer(Integer customerId) {
        findByCustomerId(customerId);
        customerRepository.deleteById(customerId);
    }
}

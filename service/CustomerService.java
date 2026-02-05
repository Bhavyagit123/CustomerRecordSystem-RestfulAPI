package com.codegnan.service;



import java.util.List;

import com.codegnan.model.Customer;

	public interface CustomerService {
		public Customer addCustomer(Customer customer);
		public Customer findByCustomerId(Integer customerId);
		public Customer updateCustomer(Integer customerId,Customer customer);
		public List<Customer> findAllCustomers();
		public void deleteCustomer(Integer customerId);

	}




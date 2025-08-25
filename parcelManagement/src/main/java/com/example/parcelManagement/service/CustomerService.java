package com.example.parcelManagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.parcelManagement.enums.Role;
import com.example.parcelManagement.model.Customer;
import com.example.parcelManagement.model.User;
import com.example.parcelManagement.repository.CustomerRepository;
import com.example.parcelManagement.repository.UserRepository;

@Service
public class CustomerService {

	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired UserRepository userRepository;
	
	
	public Customer insert(Customer customer) {
		User user  = customer.getUser();
		user.setRole(Role.CUSTOMER);
		
		user = userRepository.save(user);
		customer.setUser(user);
		
		return customerRepository.save(customer);
	}
}

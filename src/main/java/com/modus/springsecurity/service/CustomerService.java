package com.modus.springsecurity.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.modus.springsecurity.entity.Customer;
import com.modus.springsecurity.repository.CustomerRepo;

@Service
public class CustomerService implements UserDetailsService{
	
	@Autowired
	private CustomerRepo customerRepo;
	
	@Autowired
	private BCryptPasswordEncoder pswdEncoder;
	
	public boolean saveCustomer(Customer customer) {
		
		String encodedpwd = pswdEncoder.encode(customer.getPwd());
		customer.setPwd(encodedpwd);
		
		Customer savedData = customerRepo.save(customer);
		return savedData.getCid()!=null;
	}

	//Load user record
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		Customer c = customerRepo.findByEmail(email);
		
		return new User(c.getEmail(), c.getPwd(), Collections.EMPTY_LIST);
	}

}

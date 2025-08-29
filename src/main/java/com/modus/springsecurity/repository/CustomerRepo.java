package com.modus.springsecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.modus.springsecurity.entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Integer>{

	public Customer findByEmail(String email);
	
}

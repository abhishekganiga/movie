package com.myp.service;

import java.util.List;

import com.myp.repo.entity.Customer;

public interface CustomerService {
	
	Customer addcustomer(Customer customer);
	
	Customer updatecustomer(Customer customer);
	
	void deletecustomer(Integer customerId);
	
	Customer findcustomerbyid(Integer customerId);
	
	List<Customer>findallcustomer();

}

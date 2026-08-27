package com.myp.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myp.repo.CustomerRepository;
import com.myp.repo.entity.Customer;
import com.myp.service.CustomerService;
@Service
public class CustomerServiceimpl implements CustomerService {
	@Autowired
	private CustomerRepository customerrepo;

	@Override
	public Customer addcustomer(Customer customer) {
		return  customerrepo.save(customer) ;
	}

	@Override
	public Customer updatecustomer(Customer customer) {
		
		return  customerrepo.save(customer);
	}

	@Override
	public void deletecustomer(Integer customerId) {
		customerrepo.deleteById(customerId);
		
	}

	@Override
	public Customer findcustomerbyid(Integer customerId) {
		
		return customerrepo.findById(customerId).orElse(null);
	}

	@Override
	public List<Customer> findallcustomer() {
		
		return customerrepo.findAll();
	}

}

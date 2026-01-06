/**
 * 
 */
package com.esci.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.esci.bean.Customer;

/**
 * 
 */
@Service
public class CustomerService {

	static List<Customer> customerList =
	        new ArrayList<>(Arrays.asList(
	                new Customer(110, "Pravin", "Solapur"),
	                new Customer(111, "Amit", "Pune")
	        ));
	
	public List<Customer> getAllCustomerDetails() {

		return customerList;
	}
	
	public String deleteCustomer(long customerId) {
		
		customerList.removeIf(c -> customerId == c.getCustomerId());
		return "Customer is deleted by id: "+customerId;
	}
	
	public String updateCustomer (long customerId, Customer customerDetail) {
		

	    Customer existingCustomer = customerList.stream()
	            .filter(c -> c.getCustomerId() == customerId)
	            .findFirst()
	            .orElse(null);

	    if (existingCustomer == null) {
	        throw new RuntimeException("Customer not found with id: " + customerId);
	    }


	    existingCustomer.setCustomerName(customerDetail.getCustomerName());
	    existingCustomer.setCustomerId(customerDetail.getCustomerId());
	    existingCustomer.setAddress(customerDetail.getAddress());
	    

	    System.out.println("Customer " + existingCustomer.getCustomerName() + " updated!");

	    return "Customer "+existingCustomer.getCustomerName()+" is updated.";
	}
	
	public String createCustomer(Customer customer) {
		
		customerList.add(customer);
		return "Customer "+customer.getCustomerName()+" is added.";
	}
}

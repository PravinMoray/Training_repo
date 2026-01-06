/**
 * 
 */
package com.esci.rest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.esci.bean.Customer;
import com.esci.service.CustomerService;

import jakarta.ws.rs.core.MediaType;

/**
 * 
 */
@RestController
public class CustomerController {
	
	@Autowired
	CustomerService service;
	
	
	@RequestMapping(value = "/list", produces = MediaType.APPLICATION_JSON,
			method = RequestMethod.GET)
	public List<Customer> getAllCustomerDetails() {

		// set some data here hard coded
		System.out.println("In GET method...");

		return service.getAllCustomerDetails();
	}
	
	
	@RequestMapping(value = "/delete/{customerId}", produces = MediaType.APPLICATION_JSON,
			method = RequestMethod.DELETE)
	public String deleteCustomer(@PathVariable long customerId) {
		System.out.println("In DELETE method...");
		return service.deleteCustomer(customerId);
	}
	
	@RequestMapping(value = "/update/{customerId}", consumes = MediaType.APPLICATION_JSON,
			method = RequestMethod.PUT)
	public String updateCustomer (@PathVariable long customerId, @RequestBody Customer customerDetail) {
		System.out.println("In PUT method...");

	    return service.updateCustomer(customerId, customerDetail);
	}
	
	@RequestMapping(value = "/create", consumes = MediaType.APPLICATION_JSON,
			method = RequestMethod.POST)
	public String createCustomer(@RequestBody Customer customer) {
		System.out.println("In POST method...");
		return service.createCustomer(customer);
	}

}

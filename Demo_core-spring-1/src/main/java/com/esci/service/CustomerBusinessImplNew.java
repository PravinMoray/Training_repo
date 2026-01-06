/**
 * 
 */
package com.esci.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;





/**
 * 
 */
public class CustomerBusinessImplNew implements CustomerInterface{
	
static List<Customer> customerList ;
	
	public CustomerBusinessImplNew(List<Customer> list) {
		this.customerList = list;	
	}
	
	public CustomerBusinessImplNew() {
		customerList =
		        new ArrayList<>(Arrays.asList(
		                new Customer("Pravin", 1),
		                new Customer("Amit", 2)
		        ));
		
		System.out.println("CustomerBusinessImplNew object created!");
	}

	@Override
	public void createCustomer(String name, int id) {
		customerList.add(new Customer(name,id));
		
	}

	@Override
	public void updateCustomer(String name, String newName) {
		customerList.stream()
        .filter(c -> c.getName().equals(name))
        .findFirst()
        .ifPresent(c -> c.setName(newName));
		
		System.out.println("customer  "+name+"  updated!");
	}

	@Override
	public void deleteCustomer(String name) {
		customerList.removeIf(c -> name.equals(c.getName()));
		
		System.out.println("customer "+name+" deleted!");
		
	}

	@Override
	public void listCustomer() {
		System.out.println("Customer list:");
		
		customerList.forEach(c -> System.out.println(c.getName()));
		
	}

}

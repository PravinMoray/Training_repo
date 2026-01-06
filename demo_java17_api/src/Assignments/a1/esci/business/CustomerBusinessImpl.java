/**
 * 
 */
package assignments.a1.esci.business;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import assignments.a1.esci.beans.Customer;



/**
 * 
 */
public class CustomerBusinessImpl implements CustomerInterface{
	
	static List<Customer> customerList ;
	
	public CustomerBusinessImpl(List<Customer> list) {
		this.customerList = list;	
	}

	@Override
	public void createCustomer(String name, int id) {
		customerList.add(new Customer(name,id));
		System.out.println("Customer created!");
		
	}

	@Override
	public void updateCustomer(String name, String newName) {
		for (Customer c : customerList) {
	        if (c.getName().equals(name)) {
	            c.setName(newName);
	            break; // assuming name is unique
	        }
	    }
		System.out.println("Customer updated!");
		
	}

	@Override
	public void deleteCustomer(String name) {
		Iterator<Customer> iterator = customerList.iterator();
		
		while(iterator.hasNext()) {
			Customer c = iterator.next();
			if(c.getName().equals(name))
				iterator.remove();
			
		}
		System.out.println("Customer deleted!");
		
	}

	@Override
	public void listCustomer() {
		System.out.println("Customer list:");
		for(Customer c: customerList)
			System.out.println(c.getName());
		
	}

}

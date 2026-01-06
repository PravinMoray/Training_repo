/**
 * 
 */
package assignments.a1.esci.business;

import java.util.List;

import assignments.a1.esci.beans.Customer;

/**
 * 
 */
public class CustomerBusinessImplNew implements CustomerInterface{
	
static List<Customer> customerList ;
	
	public CustomerBusinessImplNew(List<Customer> list) {
		this.customerList = list;	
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

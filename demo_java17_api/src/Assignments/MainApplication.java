/**
 * 
 */
package assignments;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;



/**
 * 
 */
public class MainApplication {

	static List<Customer> customerList =
	        new ArrayList<>(Arrays.asList(
	                new Customer("Pravin", 1),
	                new Customer("Amit", 2)
	        ));
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Customer operations using stream/ lambda");
		customerList();
		createCustomer("Manoj", 12);
		customerList();
		updateCustomer("Amit", "AmitKumar");
		customerList();
		deleteCustomer("Pravin");
		customerList();

	}
	
	static void createCustomer(String name, int id) {
		customerList.add(new Customer(name,id));
		System.out.println("customer  "+name+"  created!");
	}
	
	static void updateCustomer(String name, String newName) {
		
		customerList.stream()
        .filter(c -> c.getName().equals(name))
        .findFirst()
        .ifPresent(c -> c.setName(newName));
		
		System.out.println("customer  "+name+"  updated!");
		
	}
	
	static void deleteCustomer(String name) {
		
		customerList.removeIf(c -> name.equals(c.getName()));
		
		System.out.println("customer "+name+" deleted!");
	}
	
	static void customerList() {

		System.out.println("Customer list:");
		
		customerList.forEach(c -> System.out.println(c.getName()));
	}


}

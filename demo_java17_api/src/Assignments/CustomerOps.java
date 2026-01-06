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
public class CustomerOps {

	/**
	 * @param args
	 */
	
	//static List<Customer> customerList=Arrays.asList(new Customer("Pravin", 1), new Customer("Amit",2));
	
	static List<Customer> customerList =
	        new ArrayList<>(Arrays.asList(
	                new Customer("Pravin", 1),
	                new Customer("Amit", 2)
	        ));
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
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
	}
	
static void updateCustomer(String name, String newName) {
		
		for (Customer c : customerList) {
	        if (c.getName().equals(name)) {
	            c.setName(newName);
	            break; // assuming name is unique
	        }
	    }
	}
	
	static void deleteCustomer(String name) {
		
		Iterator<Customer> iterator = customerList.iterator();
		
		while(iterator.hasNext()) {
			Customer c = iterator.next();
			if(c.getName().equals(name))
				iterator.remove();
			
		}
	}
	
	static void customerList() {

		System.out.println("Customer list:");
		for(Customer c: customerList)
			System.out.println(c.getName());
	}

}

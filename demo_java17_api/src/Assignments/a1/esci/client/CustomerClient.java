/**
 * 
 */
package assignments.a1.esci.client;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import assignments.a1.esci.beans.Customer;
import assignments.a1.esci.business.CustomerBusinessImpl;
import assignments.a1.esci.business.CustomerBusinessImplNew;



/**
 * 
 */
public class CustomerClient {

	/**
	 * @param args
	 */
	
	static List<Customer> customerList =
	        new ArrayList<>(Arrays.asList(
	                new Customer("Pravin", 1),
	                new Customer("Amit", 2)
	        ));
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * CustomerBusinessImpl customerBusinessImpl = new
		 * CustomerBusinessImpl(customerList);
		 * System.out.println("------customerBusinessImpl created !!!");
		 * 
		 * customerBusinessImpl.createCustomer("Shailesh", 5);
		 * customerBusinessImpl.updateCustomer("Amit", "AmitKumar");
		 * customerBusinessImpl.deleteCustomer("Pravin"); cu
		 stomerBusinessImpl.listCustomer();
		 */
		
		
		CustomerBusinessImplNew customerBusinessImplNew = new CustomerBusinessImplNew(customerList);
		System.out.println("\n------customerBusinessImplNew created !!!");
		
		int cust_choice = -1;
		Scanner sc = new Scanner(System.in);
		
		do {
			System.out.println("\n1. list customers \n2. add customer \n3. update customer \n4. delete customer \n0 for exit \nEnter your choice \n");
			
			cust_choice = sc.nextInt();
			
			switch(cust_choice) {
			case 1:
				customerBusinessImplNew.listCustomer();
				break;
				
			case 0:
				System.out.println("good bye !!!");
				break;
				
			default:
		        System.out.println("Invalid choice. Try again.");	
			}
		}while(cust_choice != 0);
		
		//customerBusinessImplNew.createCustomer("Shailesh", 5);
		

		/*
		 * System.out.print("Enter customer name: "); String name = sc.nextLine();
		 * 
		 * System.out.print("Enter customer id: "); int id = sc.nextInt();
		 */
	    
	   // customerBusinessImplNew.createCustomer(name, id);

		//customerBusinessImplNew.updateCustomer("Amit", "AmitKumar");
		//customerBusinessImplNew.deleteCustomer("Pravin");
		//customerBusinessImplNew.listCustomer();
		


	}

}

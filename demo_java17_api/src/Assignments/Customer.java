/**
 * 
 */
package assignments;

/**
 * 
 */
public class Customer {
	
	
	
	Customer(String name, int id)
	{
		this.name = name;
		this.customerId = id;
	}
	
	private String name;
	private int customerId;
	
	public String getName() {
		return this.name;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public void setName(String name) {
		this.name = name;
	}
	

}

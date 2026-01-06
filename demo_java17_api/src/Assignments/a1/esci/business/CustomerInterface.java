package assignments.a1.esci.business;

public interface CustomerInterface {
	
	public void createCustomer(String name, int id);
	
	public void updateCustomer(String name, String newName);
	
	public void deleteCustomer(String name);
	
	public void listCustomer();

}

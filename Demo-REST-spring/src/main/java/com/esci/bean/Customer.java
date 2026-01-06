/**
 * 
 */
package com.esci.bean;

/**
 * 
 */
public class Customer {

	private Integer customerId;
	private String customerName;
	private String address;

	public Customer(Integer id, String name, String address) {
		this.customerName = name;
		this.customerId = id;
		this.address = address;
	}

	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

}

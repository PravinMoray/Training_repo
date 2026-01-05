/**
 * 
 */
package com.demo.product;

/**
 * 
 */
public interface Calculator {
	
	public default double add(int a, int b) {
		return a+b;
	};
	
	public double substract(int a, int b); 
	
	public double multiply(int a, int b); 
	
	public double divide(int a, int b); 

}

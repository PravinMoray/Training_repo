/**
 * 
 */
package com.demo.product;

/**
 * 
 */
public class ChinaCalculator implements Calculator{

	@Override
	public double add(int a, int b) {
		// TODO Auto-generated method stub
		return a+b+1;
	}

	@Override
	public double substract(int a, int b) {
		// TODO Auto-generated method stub
		return a-b+1;
	}

	@Override
	public double multiply(int a, int b) {
		// TODO Auto-generated method stub
		return a*b+1;
	}

	@Override
	public double divide(int a, int b) {
		// TODO Auto-generated method stub
		return a/b+1;
	}

}

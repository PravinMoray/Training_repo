/**
 * 
 */
package com.demo.product;

/**
 * 
 */


public class CalApplication {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChinaCalculator chinaCal = new ChinaCalculator();
		
		System.out.println("China Calculator------------");
		System.out.println(chinaCal.add(2, 3));
		//chinaCal.add(2, 3);
		System.out.println(chinaCal.substract(5, 2));
		System.out.println(chinaCal.multiply(7, 3));
		System.out.println(chinaCal.divide(35, 5));
		
		IndianCalculator indianaCal = new IndianCalculator();
		
		System.out.println("\nIndian Calculator------------");
		System.out.println(indianaCal.add(2, 3));
		System.out.println(indianaCal.substract(5, 2));
		System.out.println(indianaCal.multiply(7, 3));
		System.out.println(indianaCal.divide(35, 5));

	}

}

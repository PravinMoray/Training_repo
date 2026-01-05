/**
 * 
 */
package com.demo.java17;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 
 */
public class Stream_demo {

	/**
	 * @param args
	 */
	
	// static collection here 
	
	static List<Integer> inList=Arrays.asList(1,2,4,5,6,8,9,77,88,99,100);

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Stream<String> emptyStream = Stream.empty();
        System.out.println("Number of elements in the stream: " + emptyStream.count());
    
        beforeJava11();
        fromJava11();
        

	}
	
	

	//stream API
	
	
	// old Approcah to get write the code 
	
	 // private methods 
	
	private static void beforeJava11() {
	
	List <Integer> evenList=new ArrayList<Integer>();
	
	// logic here to iterate the even number list
	
	  for(int i : inList) {
		  
	    if(i%2==0) {	  
	    	
	    	evenList.add(i);
	  }
	    System.out.println("print the even number list-->" +evenList);
		
	}

	 //  same impl with stream with lambda expression 
	}  
	 
	
	private static void fromJava11() {
		  
		  
	 System.out.println(
			 "Even Number List :-->" +inList.stream().filter(i -> i%2 == 0).collect(Collectors.toList()));
	 	
		
	  }

}

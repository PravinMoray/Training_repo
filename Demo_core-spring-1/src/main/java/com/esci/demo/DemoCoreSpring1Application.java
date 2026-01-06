package com.esci.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.esci.config.AppConfig;
import com.esci.service.CustomerBusinessImplNew;
import com.esci.service.HelloWorld;

@SpringBootApplication
public class DemoCoreSpring1Application {

	public static void main(String[] args) {
		//SpringApplication.run(DemoCoreSpring1Application.class, args);
		
ApplicationContext context=SpringApplication.run(AppConfig.class);
		
        // look up to bean classs 
       
		 HelloWorld lookup=(HelloWorld) context.getBean("helloBean");
		 
		 CustomerBusinessImplNew customerImpl = (CustomerBusinessImplNew) context.getBean("customerImplBean");
      
		 System.out.println(lookup.printDetails("ESCI Training"));
		 
		 customerImpl.listCustomer();
		 customerImpl.createCustomer("Shailesh", 6);
		 customerImpl.updateCustomer("Amit", "Amitkumar");
		 customerImpl.deleteCustomer("Pravin");
		 
		 customerImpl.listCustomer();
	
	}

}

/**
 * 
 */
package com.esci.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.esci.service.HelloWorlImpl;
import com.esci.service.HelloWorld;

/**
 * 
 */
@Configuration
public class HelloWorldConfig {
	
	@Bean(name="helloBean")
	public HelloWorld helloWorld() {
		
		return new HelloWorlImpl();
	}

}

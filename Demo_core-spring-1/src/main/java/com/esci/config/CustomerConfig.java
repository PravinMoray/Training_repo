/**
 * 
 */
package com.esci.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.esci.service.CustomerBusinessImplNew;

/**
 * 
 */
@Configuration
public class CustomerConfig {
	
	@Bean(name="customerImplBean")
	public CustomerBusinessImplNew customerBusinessImpl() {
		
		return new CustomerBusinessImplNew();
	}

}

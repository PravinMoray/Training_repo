/**
 * 
 */
package com.esci.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import com.esci.service.HelloWorlImpl;
import com.esci.service.HelloWorld;

/**
 * 
 */
@Configuration
@Import({HelloWorldConfig.class, CustomerConfig.class})
public class AppConfig {
	
}

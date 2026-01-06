/**
 * 
 */
package com.esci.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 
 */
@RestController
public class HelloRestController {
	
	@GetMapping("/hello")
	public String HelloWorldService() {
		return "This is my REST service!!!";
	}
}

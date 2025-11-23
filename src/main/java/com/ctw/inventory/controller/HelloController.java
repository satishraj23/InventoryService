package com.ctw.inventory.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	
	
	@GetMapping("/helloInventory")
	public String helloInventoryService() {
		return "Hello from Inventory Service";	
	}

}

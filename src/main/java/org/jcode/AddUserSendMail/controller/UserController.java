package org.jcode.AddUserSendMail.controller;

import org.jcode.AddUserSendMail.Enity.Customer;
import org.jcode.AddUserSendMail.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	
	@Autowired
	private JPAHelper jpa;
	
	@Autowired
	CustomerService custService;
	
	@PostMapping("/addUser")
	public String addUser(@RequestBody Customer customer) {
		return custService.addUser(customer);
	}
}

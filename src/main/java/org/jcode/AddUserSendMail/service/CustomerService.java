package org.jcode.AddUserSendMail.service;

import java.util.Optional;

import org.jcode.AddUserSendMail.Enity.Customer;
import org.jcode.AddUserSendMail.controller.JPAHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
	
	@Autowired
	JPAHelper jpa;
	
	@Autowired
	Mailsender sender;
	
	public String addUser(Customer customer) {
		
		if(!jpa.existsById(customer.getEmail())) {
			jpa.save(customer);
			sender.sendMail(customer.getEmail());
			return "You Register Successfully...";
		}
		
		else return "You are allready Register..";
		
	}
}

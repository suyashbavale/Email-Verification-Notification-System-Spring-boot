package org.jcode.AddUserSendMail.controller;

import org.jcode.AddUserSendMail.Enity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPAHelper extends JpaRepository<Customer, String>{

}

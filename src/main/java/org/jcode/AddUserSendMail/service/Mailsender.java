package org.jcode.AddUserSendMail.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class Mailsender {
	
	@Autowired
	JavaMailSender jms;
	
	public void sendMail(String email) {
		SimpleMailMessage mail = new SimpleMailMessage();
		
		mail.setTo(email);
		mail.setText("User Registered Successfully");
		mail.setSubject("Registration Success..");
		
		jms.send(mail);
	}

}

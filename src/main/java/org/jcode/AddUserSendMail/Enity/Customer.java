package org.jcode.AddUserSendMail.Enity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Customer {
	@Id
	private String email;
	private String name;
	private Integer age;
	private String gender;
}

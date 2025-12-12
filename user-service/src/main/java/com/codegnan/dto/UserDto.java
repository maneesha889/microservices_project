package com.codegnan.dto;

import java.io.Serializable;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserDto implements Serializable{

	private Integer userId;
	private String firstName;
	private String lastName;
	private String emailAddress;
	private String contact;
	private CredentialDto credential;
	
}

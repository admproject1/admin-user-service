package com.auth.request;

import lombok.Data;

@Data
public class AuthRequest {

	    private String usuario;
		
	    private String correo;
		
		private String password;
			
		private String token;


}

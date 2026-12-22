package com.auth.request.auth;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthRequest {

	    private String usuario;
		
	    private String correo;
		
	    private String password;
}

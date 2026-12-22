package com.auth.response.auth;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {

	private String usuario;
	
    private String correo;
    
    private String token;
	
}

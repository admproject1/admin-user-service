package com.auth.dto.auth;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AutentificacionDto {
	
	public String nombre;
	
	public String password;

}

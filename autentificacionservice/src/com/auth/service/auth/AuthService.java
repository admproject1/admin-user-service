package com.auth.service.auth;

import com.auth.dto.LoginUsuarioDto;
import com.auth.request.AuthRequest;

public interface AuthService {
	
	public AuthRequest authAltaUsuario(LoginUsuarioDto dto);
	
	public AuthRequest authGenerarToken(AuthRequest dto);
}

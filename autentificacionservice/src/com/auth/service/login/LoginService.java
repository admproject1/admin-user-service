package com.auth.service.login;

import com.auth.dto.login.LoginUsuarioDto;

public interface LoginService {

	public LoginUsuarioDto buscarCorreo(LoginUsuarioDto dto);
	
	public LoginUsuarioDto buscarNombre(LoginUsuarioDto dto);
	
	
}

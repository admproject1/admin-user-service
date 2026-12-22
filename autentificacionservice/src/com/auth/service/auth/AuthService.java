package com.auth.service.auth;
import com.auth.entity.Autentificacion;
import com.auth.request.auth.AuthRequest;
import com.auth.response.auth.AuthResponse;

public interface AuthService {
		
	public AuthResponse authGenerarToken(AuthRequest request);
	public AuthResponse buscaCorreo(String correo);
	public AuthResponse buscaNombre(String nombre_usiario);
	public AuthResponse guardar(Autentificacion aue);
}

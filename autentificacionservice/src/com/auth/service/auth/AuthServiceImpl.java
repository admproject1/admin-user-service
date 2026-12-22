package com.auth.service.auth;

import java.util.Optional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.auth.entity.Autentificacion;
import com.auth.mapper.AuthMapper;
import com.auth.repositories.AuthRepository;
import com.auth.request.auth.AuthRequest;
import com.auth.response.auth.AuthResponse;
import com.auth.service.ServiceTemplate;
import com.exception.auth.AuthException;
import com.security.jwt.JwtTokenOperator;

@Service
public class AuthServiceImpl extends ServiceTemplate implements AuthService {

	protected final Logger logger = LogManager.getLogger(getClass());

	@Autowired
	private AuthRepository authRepository;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtTokenOperator jwtTokenOperator;
	
	@Autowired
	private AuthMapper authmapper;

	@Override
	public AuthResponse authGenerarToken(AuthRequest request) {
		logger.info(">>authGenerarToken<<");

		return Optional.ofNullable(request).flatMap(req -> authRepository.findByCorreo(req.getCorreo()))
				.filter(autenticado -> autenticado.isActivo()).map(autenticado -> {
					String token = this.autentificar(request, autenticado);
					AuthResponse res= this.authmapper.entityToResponse(autenticado);
					res.setToken(token);
					return res;
				}).orElseThrow(() -> new AuthException("No se ha podido autentificar"));
	}

	public String autentificar(AuthRequest req, Autentificacion au) {
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(au.getNombreusuario(), req.getPassword()));
		return jwtTokenOperator.generateToken(authentication);
	}

	@Override
	@Transactional(readOnly = true)
	public AuthResponse buscaCorreo(String correo) {
		return authmapper.entityToResponse(authRepository.findByCorreo(correo).get());
	}

	@Override
	@Transactional(readOnly = true)
	public AuthResponse buscaNombre(String nombre_usiario) {
		return authmapper.entityToResponse(authRepository.findByNombreusuario(nombre_usiario).get());
	}

	@Override
	public AuthResponse guardar(Autentificacion aue) {
		// TODO Auto-generated method stub
		return null;
	}
	
}

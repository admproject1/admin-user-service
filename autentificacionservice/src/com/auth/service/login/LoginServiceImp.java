package com.auth.service.login;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.auth.dto.login.LoginUsuarioDto;
import com.auth.entity.LoginUsuario;
import com.auth.mapper.LoginUsuarioMapper;
import com.auth.repositories.login.LoginRepository;

import lombok.NonNull;

@Service
public class LoginServiceImp implements LoginService{

	@Autowired
	private LoginRepository loginRepository;
	
    @Autowired
	private LoginUsuarioMapper lumapper;

	@Override
	@Transactional(readOnly = true)
	public LoginUsuarioDto buscarCorreo(@NonNull LoginUsuarioDto dto) {
		LoginUsuario loginUsuario=loginRepository.findByCorreo(dto.getCorreo()).get();
		return this.lumapper.loginUserEntityToLoguinUserDto(loginUsuario);
	}

	@Override
	@Transactional(readOnly = true)
	public LoginUsuarioDto buscarNombre(LoginUsuarioDto dto) {
		// TODO Auto-generated method stub
		return null;
	}
}

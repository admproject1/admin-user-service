package com.auth.service.login;

import javax.validation.constraints.Email;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.auth.dto.LoginUsuarioDto;
import com.auth.entity.LoginUsuario;
import com.auth.mapper.LoginUsuarioMapper;
import com.auth.repositories.LoginUsuarioAuthRepository;

import lombok.NonNull;

@Service
public class LoginServiceImp implements LoginService{

	@Autowired
	private LoginUsuarioAuthRepository loginUsuarioAuthRepository;
	
    @Autowired
	private LoginUsuarioMapper lumapper;

	@Override
	public LoginUsuarioDto guardarUsuarioLogin(@NonNull LoginUsuarioDto dto) {
		
		LoginUsuario loginU=this.lumapper.loginUserDtoToLoguinUserEntity(dto);
		return this.lumapper.loginUserEntityToLoguinUserDto(
				loginUsuarioAuthRepository.save(
						loginU
						)
				);
		
	}
	private LoginUsuarioDto mappLoginUsuarioToLoginUserDto(LoginUsuario entity ) {
		return this.lumapper.loginUserEntityToLoguinUserDto(entity);
	}

	@Override
	public LoginUsuarioDto buscarLoginPorCorreo(LoginUsuarioDto dto) {
		// TODO Auto-generated method stub
		LoginUsuario loginUsuario=loginUsuarioAuthRepository.findByCorreo(dto.getCorreo()).get();
		
		return mappLoginUsuarioToLoginUserDto(loginUsuario);
	}
}

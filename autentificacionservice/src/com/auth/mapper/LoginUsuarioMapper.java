package com.auth.mapper;

import org.mapstruct.Mapper;

import com.auth.dto.login.LoginUsuarioDto;
import com.auth.entity.LoginUsuario;

@Mapper()
public interface LoginUsuarioMapper {
	
	
	public LoginUsuarioDto loginUserEntityToLoguinUserDto(LoginUsuario lu);
	
	public LoginUsuario loginUserDtoToLoguinUserEntity(LoginUsuarioDto luDto );
	
}

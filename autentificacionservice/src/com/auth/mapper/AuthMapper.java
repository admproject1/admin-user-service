package com.auth.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.auth.entity.Autentificacion;
import com.auth.response.auth.AuthResponse;

@Mapper
public interface AuthMapper {
	

	@Mapping(source ="nombreusuario",target = "usuario")
	public AuthResponse entityToResponse (Autentificacion aue);

}

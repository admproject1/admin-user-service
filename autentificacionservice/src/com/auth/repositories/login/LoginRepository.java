package com.auth.repositories.login;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.auth.entity.LoginUsuario;

public interface LoginRepository extends  JpaRepository<LoginUsuario,UUID >{
	
	public Optional<LoginUsuario> findByCorreo(String corro);
}

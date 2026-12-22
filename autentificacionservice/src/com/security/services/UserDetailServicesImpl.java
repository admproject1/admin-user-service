package com.security.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.auth.entity.Autentificacion;
import com.auth.repositories.AuthRepository;

@Service
public class UserDetailServicesImpl implements UserDetailsService {
	
	@Autowired
	private AuthRepository AuthRepository;

	@Override
	public UserDetails loadUserByUsername(String nombre) throws UsernameNotFoundException {

        Optional<Autentificacion> auth= AuthRepository.findByNombreusuario(nombre);
		
        List<GrantedAuthority> roles = new ArrayList<>();

		if (auth.get().getRole().equalsIgnoreCase("ADM")) {

			roles.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
			roles.add(new SimpleGrantedAuthority("ROLE_USER"));
		}
		if (auth.get().getRole().equalsIgnoreCase("USU")) {

			roles.add(new SimpleGrantedAuthority("ROLE_USER"));
		}
		UserDetails user = new User(auth.get().getCorreo(), auth.get().getPassword(), roles);

		return user;
	}

}

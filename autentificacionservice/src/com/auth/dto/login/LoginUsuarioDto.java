package com.auth.dto.login;

import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

import com.auth.dto.BaseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true) // Incluye el 'id' de BaseDto + los campos de Login
@ToString(callSuper = true)          
public class LoginUsuarioDto extends BaseDto {

	@NonNull
	private String nombre;

	@NonNull
	private String correo;
	
	@Nullable
	private String role;
    
	@NonNull
	private String password;

}

package com.auth.controller;

import java.util.Optional;
import java.util.stream.Stream;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.auth.dto.PasswordDto;
import com.auth.request.AuthRequest;
import com.auth.service.auth.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autentificaciones", description = "Opciones para Autenificarse en los servicon del api")
public class AuthController {

	protected final Logger logger = LogManager.getLogger(getClass());

	@Autowired
	@Qualifier("passwordEncoder")
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	@Autowired
	public AuthService authService;

	@Operation(summary = "Codificar Contraseña")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Usuario encontrado"),
			                @ApiResponse(responseCode = "406", description = "Usuario no existe") })
	@PostMapping("${auth.passwordencryter}")
	@ResponseBody
	private ResponseEntity<String> codificapass(@RequestBody PasswordDto pass) {
		logger.info(">>codificando password....<<");
		String passEncoder = bCryptPasswordEncoder.encode(pass.getPassword());
		logger.info(">>password codificado: " + passEncoder + "<<");
		return ResponseEntity.ok(passEncoder);
	}
 
	@Operation(summary = "Genera el token para autentificarce en la API")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Se a generado el TOKEN correctamente (se enviara el token por header)"),
	                        @ApiResponse(responseCode = "401", description = "Si no esta autorizado para usar este servico") })
	@PostMapping("${auth.generarToken}")
	private ResponseEntity<?> generarToken(@RequestBody AuthRequest dto) {
		logger.info(">>generarToken<<");
		AuthRequest token = authService.authGenerarToken(dto);

		Optional<AuthRequest> user = Optional.ofNullable(token);

		if (user.isPresent())
			return ResponseEntity.status(HttpStatus.OK).header("TOKEN", user.get().getToken()).build();

		return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).build();
	}

}

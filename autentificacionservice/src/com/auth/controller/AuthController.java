package com.auth.controller;

import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.auth.request.auth.AuthRequest;
import com.auth.response.auth.AuthResponse;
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
	public AuthService authService;

	@Operation(summary = "Genera el token para autentificarce en la API")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Se a generado el TOKEN correctamente (se enviara el token por header) y por el body"),
			@ApiResponse(responseCode = "404", description = "Si no puede autentificcarse") })
	@PostMapping("${auth.generarToken}")
	private ResponseEntity<AuthResponse> generarToken(@RequestBody AuthRequest req) {
		logger.info(">>generarToken<<");
		AuthResponse res = authService.authGenerarToken(req);
		if (Optional.of(res).isPresent())
               return ResponseEntity.status(HttpStatus.OK).header("TOKEN", res.getToken()).body(res);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

	}

}

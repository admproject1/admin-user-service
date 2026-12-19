package com.auth.controller;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.auth.dto.LoginUsuarioDto;
import com.auth.request.AuthRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/login")
public class LoginUsuarioController {

	
	@Operation(summary = "Dar de alta un usuaro para que pueda autentificarce en los sercios de API")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Se da de alta el usuario, devuelde el usuario"),
	                        @ApiResponse(responseCode = "401", description = "Si no esta autorizado para usar este servico") })
	@PostMapping("${auth.alta}")
	@ResponseBody
	private ResponseEntity<?> altaUsuario(@RequestBody LoginUsuarioDto dto) {

//		Optional<AuthRequest> user = Optional.ofNullable(newLoginU);
//
//		if (user.isPresent())
//			return ResponseEntity.ok(user.get());

		return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).build();
	}	
}

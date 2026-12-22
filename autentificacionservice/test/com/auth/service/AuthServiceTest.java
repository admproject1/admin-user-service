package com.auth.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.auth.entity.Autentificacion;
import com.auth.mapper.AuthMapper;
import com.auth.repositories.AuthRepository;
import com.auth.request.auth.AuthRequest;
import com.auth.response.auth.AuthResponse;
import com.auth.service.auth.AuthServiceImpl;
import static org.mockito.Mockito.doReturn;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

	@Mock
	private AuthRepository authRepository;

	@Mock
	private AuthMapper authmapper;

	@Spy
	@InjectMocks
	private AuthServiceImpl authService;

	@Test
	void deberia_autentificar_y_crear_token() {
		String correo = "edisonzamoradaudo2@gmail.com";
        String password="edison";
		UUID id = UUID.randomUUID();
		AuthRequest req = AuthRequest.builder().correo(correo).password(password).build();
		Autentificacion au_result = Autentificacion.builder().id(id).nombreusuario("edisonzamora").role("ADM")
				.activo(true).correo(correo).build();
		AuthResponse res = AuthResponse.builder().correo(correo).token("token-jwt-123").build();

		when(authRepository.findByCorreo(correo)).thenReturn(Optional.of(au_result));

		doReturn("token-jwt-123").when(authService).autentificar(req, au_result);
		when(authmapper.entityToResponse(au_result)).thenReturn(res);

		AuthResponse respuesta = authService.authGenerarToken(req);

		assertThat(respuesta).isNotNull();
		assertThat(respuesta.getCorreo()).isEqualTo("edisonzamoradaudo2@gmail.com");
		assertThat(respuesta.getToken()).isNotBlank();
		verify(authRepository).findByCorreo("edisonzamoradaudo2@gmail.com");
	}

}

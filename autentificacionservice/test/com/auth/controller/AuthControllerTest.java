package com.auth.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import com.auth.request.auth.AuthRequest;
import com.auth.response.auth.AuthResponse;
import com.auth.service.auth.AuthServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(AuthController.class)
@ContextConfiguration(classes = {AuthController.class,AuthControllerTest.TestConfig.class })
@TestPropertySource(locations = "classpath:properties/auth.properties")
@AutoConfigureMockMvc(addFilters = false)
public class AuthControllerTest {
	
	

	@SpringBootTest
    static class TestConfig {
    }
	@Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthServiceImpl authService;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Test
    void deberiaRetornarToquen200Ok() throws Exception {
        // Arrange
		AuthRequest req = AuthRequest.builder()
				.correo("edisonzamoradaudo2@gmail.com")
				.password("edison").build();
		
		AuthResponse res = AuthResponse.builder()
				.usuario("edisonzamora")
				.correo("edisonzamoradaudo2@gmail.com")
				.token("token-jwt-123").build();

		
		when(authService.authGenerarToken(req)).thenReturn(res);

        // Act & Assert
        mockMvc.perform(post("/api/auth/generarToken")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.usuario").value("edisonzamora"))
                .andExpect(jsonPath("$.correo").value("edisonzamoradaudo2@gmail.com"))
                .andExpect(jsonPath("$.token").value("token-jwt-123"));
    }

}

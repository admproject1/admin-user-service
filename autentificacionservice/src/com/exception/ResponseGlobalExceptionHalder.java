package com.exception;

import java.time.LocalDateTime;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.exception.auth.AuthException;
import com.exception.response.auth.AuthErrorResponse;

@RestControllerAdvice
public class ResponseGlobalExceptionHalder {
	 @ExceptionHandler(AuthException.class)
	    public ResponseEntity<AuthErrorResponse> handleGeneric(
	    		AuthException ex,
	            HttpServletRequest request) {
	    

		 AuthErrorResponse	error= AuthErrorResponse.builder()
		.timestamp(LocalDateTime.now())		 
		 .error("UNAUTHORIZED")
		 .status(HttpStatus.NOT_FOUND.value())
		 .message(ex.getMessage())
		 .path(request.getRequestURI())
		 .build();
	      return ResponseEntity
	    		  .status(HttpStatus.NOT_FOUND)
	    		  .body(error);
	    }
	 
	 @ExceptionHandler(BadCredentialsException.class)
	 public ResponseEntity<AuthErrorResponse> handleBadCredentials(
	         BadCredentialsException ex,
	         HttpServletRequest request) {

		 AuthErrorResponse	error= AuthErrorResponse.builder().build();
	     error.setTimestamp(LocalDateTime.now());
	     error.setStatus(HttpStatus.UNAUTHORIZED.value());
	     error.setError("UNAUTHORIZED");
	     error.setMessage("Usuario o contraseña incorrectos");
	     error.setPath(request.getRequestURI());

			return ResponseEntity
	             .status(HttpStatus.UNAUTHORIZED)
	             .body(error);
	 }
	 
}

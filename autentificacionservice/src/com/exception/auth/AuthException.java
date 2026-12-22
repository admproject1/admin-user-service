package com.exception.auth;

public class AuthException extends RuntimeException {
  
	/**
	 * 
	 */
	private static final long serialVersionUID = -5189499297140211083L;

	public AuthException(String mensaje) {
        super(mensaje);
    }
}
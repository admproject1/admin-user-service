package com.services.rexpres.aspect;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ComprobacionAspect {
	
	@Before("execution(* com.auth.service..*.*(..))")
	public void antesDeEjecutar(JoinPoint joinPoint) {
	    Object[] argumentos = joinPoint.getArgs();
	    System.out.println("Datos recibidos antes de entrar: " + Arrays.toString(argumentos));
	}
	
	@Around("execution(* com.auth.service..*.*(..))")
	public Object logExecution(ProceedingJoinPoint joinPoint) throws Throwable {
		System.out.println("inciando..............................");
		
		long inicio = System.currentTimeMillis();

		try {
			return joinPoint.proceed();
		} finally {
			long fin = System.currentTimeMillis();

			System.out.println(joinPoint.getSignature().getName() + " ejecutado en " + (fin - inicio) + " ms");
		}
	}
	@AfterReturning(
		    pointcut = "execution(* com.auth.service..*.*(..))",
		    returning = "resultado" // Debe coincidir con el nombre del parámetro abajo
		)
		public void despuesDeRetornar(JoinPoint joinPoint, Object resultado) {
		    // Lo que se le envió al método
		    Object[] argumentos = joinPoint.getArgs();
		    
		    // Lo que el método devolvió
		    System.out.println("Entró: " + Arrays.toString(argumentos) + " | Salió: " + resultado);
		}

}

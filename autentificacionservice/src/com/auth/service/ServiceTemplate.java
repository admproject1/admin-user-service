package com.auth.service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Service;

@Service
public class ServiceTemplate {

	@PersistenceContext
    protected EntityManager entityManager;
	
	
	
}

package com.auth.entity;
import java.util.UUID;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "LOGINUSUARIO")
public class LoginUsuario {
	
	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private UUID  id;
	
	private String correo;
	
	private String password;
	
	private String nombre;
	
	private String role;
	@PrePersist
    public void generarId() {
        if (this.id == null) {
            this.id = UUID.randomUUID();
        }
	}
}

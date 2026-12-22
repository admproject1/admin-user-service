package com.auth.entity;

import java.util.UUID;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "AUTENTIFICACION")
public class Autentificacion {
	
	@Id
	@Column(name = "id")
	private UUID  id;
	
	private String correo;
	
	private String nombreusuario;
	
	private String role;
	
	private String password;
	
	private boolean activo;
	
	public void generarId() {
        if (this.id == null) {
            this.id = UUID.randomUUID();
        }
	}
	
	

}

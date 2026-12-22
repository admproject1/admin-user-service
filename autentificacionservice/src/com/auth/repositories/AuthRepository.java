package com.auth.repositories;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.auth.entity.Autentificacion;

@Repository
public interface AuthRepository extends JpaRepository<Autentificacion,UUID > {

Optional<Autentificacion> findByCorreo(String correo);

Optional<Autentificacion> findByNombreusuario(String nombre);


}

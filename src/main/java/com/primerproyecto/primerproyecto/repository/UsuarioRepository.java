package com.primerproyecto.primerproyecto.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.primerproyecto.primerproyecto.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}

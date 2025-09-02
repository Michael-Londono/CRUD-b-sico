package com.primerproyecto.primerproyecto.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

import com.primerproyecto.primerproyecto.dto.UsuarioDTO;
import com.primerproyecto.primerproyecto.entity.Usuario;
import com.primerproyecto.primerproyecto.repository.UsuarioRepository;

@Service
@Transactional
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id " + id));
    }

    public Usuario crear(UsuarioDTO dto) {
        if (usuarioRepository.existsByCorreo(dto.getCorreo())) {
            throw new RuntimeException("Ya existe un usuario con el correo " + dto.getCorreo());
        }
        Usuario u = new Usuario(dto.getNombre(), dto.getApellido(), dto.getCorreo(), dto.getClave());
        return usuarioRepository.save(u);
    }

    public Usuario actualizar(Long id, UsuarioDTO dto) {
        Usuario u = buscarPorId(id);
        if (!u.getCorreo().equals(dto.getCorreo()) && usuarioRepository.existsByCorreo(dto.getCorreo())) {
            throw new RuntimeException("Ya existe un usuario con el correo " + dto.getCorreo());
        }
        u.setNombre(dto.getNombre());
        u.setApellido(dto.getApellido());
        u.setCorreo(dto.getCorreo());
        u.setClave(dto.getClave());
        return usuarioRepository.save(u);
    }

    public void eliminar(Long id) {
        Usuario u = buscarPorId(id);
        usuarioRepository.delete(u);
    }
}

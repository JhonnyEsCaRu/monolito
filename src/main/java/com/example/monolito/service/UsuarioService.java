package com.example.monolito.service;

import com.example.monolito.model.Usuario;
import com.example.monolito.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) { this.repository = repository; }

    public List<Usuario> listar() { return repository.findAll(); }
    public Usuario obtener(Long id) { return repository.findById(id).orElse(null); }
    public Usuario crear(Usuario u) { return repository.save(u); }
    public Usuario actualizar(Long id, Usuario u) {
        Usuario actual = repository.findById(id).orElse(null);
        if (actual == null) return null;
        actual.setNombre(u.getNombre());
        actual.setCorreo(u.getCorreo());
        return repository.save(actual);
    }
    public boolean eliminar(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }
}

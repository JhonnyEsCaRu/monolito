package com.example.monolito.service;

import com.example.monolito.model.Producto;
import com.example.monolito.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {
    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) { this.repository = repository; }

    public List<Producto> listar() { return repository.findAll(); }
    public Producto obtener(Long id) { return repository.findById(id).orElse(null); }
    public Producto crear(Producto p) { return repository.save(p); }
    public Producto actualizar(Long id, Producto p) {
        Producto actual = repository.findById(id).orElse(null);
        if (actual == null) return null;
        actual.setNombre(p.getNombre());
        actual.setPrecio(p.getPrecio());
        return repository.save(actual);
    }
    public boolean eliminar(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }
}

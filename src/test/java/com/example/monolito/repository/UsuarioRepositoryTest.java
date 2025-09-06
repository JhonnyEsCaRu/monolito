package com.example.monolito.repository;

import com.example.monolito.model.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository repository;

    @Test
    void guardarYBuscar_ok() {
        Usuario u = new Usuario();
        u.setNombre("Repo");
        u.setCorreo("repo@example.com");
        repository.save(u);

        assertThat(repository.findAll())
                .extracting(Usuario::getCorreo)
                .contains("repo@example.com");
    }
}

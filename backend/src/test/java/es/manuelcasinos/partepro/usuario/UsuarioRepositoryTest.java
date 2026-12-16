package es.manuelcasinos.partepro.usuario;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
@Testcontainers
class UsuarioRepositoryTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:18.7-alpine");

    @Autowired
    private UsuarioRepository usuarios;

    @Test
    void guardaYRecuperaUnUsuarioConSusFechasYVersion() {
        Usuario guardado = usuarios.saveAndFlush(
                new Usuario("Ana", "ana@ejemplo.com", "hash", Rol.TECNICO));

        Usuario leido = usuarios.findById(guardado.getId()).orElseThrow();

        assertThat(leido.getRol()).isEqualTo(Rol.TECNICO);
        assertThat(leido.isActivo()).isTrue();
        assertThat(leido.getCreadoEn()).isNotNull();
        assertThat(leido.getVersion()).isZero();
    }

    @Test
    void buscaPorEmailSinDistinguirMayusculas() {
        usuarios.saveAndFlush(new Usuario("Ana", "Ana@ejemplo.com", "hash", Rol.RESPONSABLE));

        assertThat(usuarios.findByEmailIgnoreCase("ana@EJEMPLO.com")).isPresent();
    }

    @Test
    void laVersionSubeAlModificarElUsuario() {
        Usuario guardado = usuarios.saveAndFlush(
                new Usuario("Ana", "ana@ejemplo.com", "hash", Rol.TECNICO));

        guardado.desactivar();
        Usuario modificado = usuarios.saveAndFlush(guardado);

        assertThat(modificado.getVersion()).isEqualTo(1);
        assertThat(modificado.isActivo()).isFalse();
    }
}

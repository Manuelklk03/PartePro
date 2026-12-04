package es.manuelcasinos.partepro.db;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;


@SpringBootTest
@Testcontainers
public class MigracionesTest {

    private void insertarUsuario(String email) {
        jdbcTemplate.update(
                "INSERT INTO usuario (id, nombre, email, password_hash, rol) VALUES (?, ?, ?, ?, ?)",
                UUID.randomUUID(), "Ana", email, "hash", "TECNICO");
    }

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:18.7-alpine");

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void flywayAplicaLaMigracionV1() {
        Integer aplicadas= jdbcTemplate.queryForObject(
            "SELECT count(*) FROM flyway_schema_history WHERE version = '1' AND success",
                Integer.class);

                assertThat(aplicadas).isEqualTo(1);
    }

    @Test
    @Transactional
    void elEmailEsUnicoSinDistinguirMayusculas() {
        insertarUsuario("Ana@ejemplo.com");

        assertThatThrownBy(() -> insertarUsuario("ana@ejemplo.com"))
                .isInstanceOf(DuplicateKeyException.class);
    }
}

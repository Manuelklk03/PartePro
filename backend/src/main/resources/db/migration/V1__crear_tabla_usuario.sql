CREATE TABLE usuario (
    id             UUID         PRIMARY KEY,
    nombre         VARCHAR(120) NOT NULL,
    email          VARCHAR(254) NOT NULL,
    password_hash  VARCHAR(255) NOT NULL,
    rol            VARCHAR(20)  NOT NULL,
    activo         BOOLEAN      NOT NULL DEFAULT TRUE,
    version        BIGINT       NOT NULL DEFAULT 0,
    creado_en      TIMESTAMPTZ  NOT NULL DEFAULT now(),
    actualizado_en TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT usuario_rol_valido CHECK (rol IN ('RESPONSABLE', 'TECNICO'))
);

CREATE UNIQUE INDEX usuario_email_unico ON usuario (lower(email));

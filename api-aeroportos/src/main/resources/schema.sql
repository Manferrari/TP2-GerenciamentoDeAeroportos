 CREATE TABLE IF NOT EXISTS aeroporto (
    id_aeroporto BIGINT PRIMARY KEY,
    nome_aeroporto VARCHAR(255),
    codigo_iata CHAR(3) NOT NULL UNIQUE,
    cidade VARCHAR(255),
    codigo_pais_iso CHAR(2),
    latitude DOUBLE,
    longitude DOUBLE,
    altitude DOUBLE
);

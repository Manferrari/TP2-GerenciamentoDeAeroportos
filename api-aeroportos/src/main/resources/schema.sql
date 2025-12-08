
CREATE TABLE aeroporto (
    id_aeroporto INT PRIMARY KEY,
    nome_aeroporto VARCHAR(255),
    codigo_iata VARCHAR(3) UNIQUE NOT NULL,
    cidade VARCHAR(255),
    codigo_pais_iso VARCHAR(2),
    latitude DOUBLE,
    longitude DOUBLE,
    altitude DOUBLE
);

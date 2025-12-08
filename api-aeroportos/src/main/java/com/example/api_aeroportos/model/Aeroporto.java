package com.example.api_aeroportos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "aeroporto")
public class Aeroporto {

    @Id
    private Integer idAeroporto;

    private String nomeAeroporto;
    private String codigoIata;
    private String cidade;
    private String codigoPaisIso;
    private Double latitude;
    private Double longitude;
    private Double altitude;

    // Getters e Setters
}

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
    public Object getAltitude() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAltitude'");
    }
    public Object getCodigoIata() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCodigoIata'");
    }
    public void setAltitude(Object altitude2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setAltitude'");
    }

    // Getters e Setters
}

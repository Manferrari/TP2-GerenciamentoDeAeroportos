package com.example.api_aeroportos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "aeroporto", uniqueConstraints = {
    @UniqueConstraint(columnNames = "codigo_iata")
})
public class Aeroporto {

    @Id
    @Column(name = "id_aeroporto")
    private Long idAeroporto;

    @Column(name = "nome_aeroporto")
    private String nomeAeroporto;

    @Column(name = "codigo_iata", length = 3, nullable = false, unique = true)
    @NotBlank
    @Size(min = 3, max = 3)
    private String codigoIata;

    @Column(name = "cidade")
    private String cidade;

    @Column(name = "codigo_pais_iso", length = 2)
    @Size(min = 2, max = 2)
    private String codigoPaisIso;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    @Column(name = "altitude")
    private Double altitude;

    public Aeroporto() {}

    // getters e setters

    public Long getIdAeroporto() {
        return idAeroporto;
    }

    public void setIdAeroporto(Long idAeroporto) {
        this.idAeroporto = idAeroporto;
    }

    public String getNomeAeroporto() {
        return nomeAeroporto;
    }

    public void setNomeAeroporto(String nomeAeroporto) {
        this.nomeAeroporto = nomeAeroporto;
    }

    public String getCodigoIata() {
        return codigoIata;
    }

    public void setCodigoIata(String codigoIata) {
        this.codigoIata = codigoIata != null ? codigoIata.toUpperCase() : null;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getCodigoPaisIso() {
        return codigoPaisIso;
    }

    public void setCodigoPaisIso(String codigoPaisIso) {
        this.codigoPaisIso = codigoPaisIso != null ? codigoPaisIso.toUpperCase() : null;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Double getAltitude() {
        return altitude;
    }

    public void setAltitude(Double altitude) {
        this.altitude = altitude;
    }
}

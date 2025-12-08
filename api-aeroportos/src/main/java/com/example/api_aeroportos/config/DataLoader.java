package com.example.api_aeroportos.config;

import com.example.api_aeroportos.model.Aeroporto;
import com.example.api_aeroportos.repository.AeroportoRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.io.*;
import java.net.URL;

@Component
public class DataLoader {

    private final AeroportoRepository repo;

    private static final String CSV_URL =
            "https://raw.githubusercontent.com/profdiegoaugusto/banco-dados/master/mysql/linguagem-consulta-dados/data/airports.csv";

    public DataLoader(AeroportoRepository repo) {
        this.repo = repo;
    }

    @PostConstruct
    public void carregar() {
        if (repo.count() > 0) return; 

        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                new URL(CSV_URL).openStream()))) {

            String linha;
            br.readLine();

            while ((linha = br.readLine()) != null) {
                String[] c = linha.split(",");

                Aeroporto a = new Aeroporto();
                a.setIdAeroporto(Long.parseLong(c[0]));
                a.setNomeAeroporto(c[1]);
                a.setCodigoIata(c[4]);
                a.setCidade(c[2]);
                a.setCodigoPaisIso(c[3]);
                a.setLatitude(Double.parseDouble(c[6]));
                a.setLongitude(Double.parseDouble(c[7]));
                a.setAltitude(Double.parseDouble(c[8]));

                repo.save(a);
            }

            System.out.println("===== Airports.csv carregado com sucesso! =====");

        } catch (Exception e) {
            throw new RuntimeException("Erro ao carregar CSV: " + e.getMessage(), e);
        }
    }
}

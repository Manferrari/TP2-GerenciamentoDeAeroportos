package com.example.api_aeroportos.config;

import com.example.api_aeroportos.model.Aeroporto;
import com.example.api_aeroportos.repository.AeroportoRepository;
import com.example.api_aeroportos.utils.PaisIsoUtils;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;

@Component
public class DataLoader implements CommandLineRunner {

    private final AeroportoRepository repository;

    public DataLoader(AeroportoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {

        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                getClass().getResourceAsStream("/airports.csv")))) {

            String linha;
            br.readLine(); 

            while ((linha = br.readLine()) != null) {

                String[] c = linha.split(",");

                Aeroporto a = new Aeroporto();
                a.setIdAeroporto(Integer.parseInt(c[0]));
                a.setNomeAeroporto(c[1]);
                a.setCodigoIata(c[2]);
                a.setCidade(c[3]);
                a.setCodigoPaisIso(PaisIsoUtils.obterIsoPais(c[4]));
                a.setLatitude(Double.parseDouble(c[5]));
                a.setLongitude(Double.parseDouble(c[6]));
                a.setAltitude(Double.parseDouble(c[7]));

                repository.save(a);
            }
        }
    }
}

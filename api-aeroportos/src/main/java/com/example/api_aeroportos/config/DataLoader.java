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
                getClass().getResourceAsStream("/aeroporto.csv")))) {

            String linha;
            br.readLine(); 

            while ((linha = br.readLine()) != null) {

                String[] c = linha.split(",");

                
                if (c.length < 8) continue;

                
                if (repository.existsByCodigoIata(c[2])) continue;

                Aeroporto a = new Aeroporto();

                try {
                    a.setIdAeroporto(Long.parseLong(c[0]));
                    a.setNomeAeroporto(c[1]);
                    a.setCodigoIata(c[2]);
                    a.setCidade(c[3]);
                    a.setCodigoPaisIso(PaisIsoUtils.obterIsoPais(c[4]));

                   
                    a.setLatitude(c[5].isEmpty() ? null : Double.parseDouble(c[5]));
                    a.setLongitude(c[6].isEmpty() ? null : Double.parseDouble(c[6]));
                    a.setAltitude(c[7].isEmpty() ? null : Double.parseDouble(c[7]));

                    repository.save(a);
                } catch (NumberFormatException ex) {
                    System.err.println("Erro ao processar linha: " + linha + " - " + ex.getMessage());
                }
            }
        }
    }
}

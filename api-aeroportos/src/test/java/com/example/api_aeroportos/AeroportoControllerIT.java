package com.example.api_aeroportos;

import com.example.api_aeroportos.model.Aeroporto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AeroportoControllerIT {

    @Autowired
    private WebTestClient webClient;

    @Test
    void fluxoCompletoCRUD() {
        Aeroporto a = new Aeroporto();
        a.setIdAeroporto(9999L);
        a.setCodigoIata("ZZZ");
        a.setNomeAeroporto("Teste");
        a.setCidade("Cidade X");
        a.setCodigoPaisIso("BR");
        a.setLatitude(10.0);
        a.setLongitude(20.0);
        a.setAltitude(100.0);

        // POST
        webClient.post()
                .uri("/api/v1/aeroportos")
                .bodyValue(a)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(Aeroporto.class);

        // GET
        webClient.get()
                .uri("/api/v1/aeroportos/ZZZ")
                .exchange()
                .expectStatus().isOk()
                .expectBody(Aeroporto.class);

        // PUT
        Aeroporto atualizacao = new Aeroporto();
        atualizacao.setNomeAeroporto("Alterado");

        webClient.put()
                .uri("/api/v1/aeroportos/ZZZ")
                .bodyValue(atualizacao)
                .exchange()
                .expectStatus().isOk()
                .expectBody(Aeroporto.class);

        // DELETE
        webClient.delete()
                .uri("/api/v1/aeroportos/ZZZ")
                .exchange()
                .expectStatus().isNoContent();

        // GET depois do DELETE
        webClient.get()
                .uri("/api/v1/aeroportos/ZZZ")
                .exchange()
                .expectStatus().isNotFound();
    }
}

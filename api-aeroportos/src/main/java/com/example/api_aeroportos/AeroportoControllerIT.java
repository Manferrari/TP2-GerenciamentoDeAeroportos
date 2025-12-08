package com.example.api_aeroportos;

import com.example.api_aeroportos.model.Aeroporto;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AeroportoControllerIT {

    @LocalServerPort
    private int port;

    private String url(String path) {
        return "http://localhost:" + port + path;
    }

    private final TestRestTemplate rest = new TestRestTemplate();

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
        ResponseEntity<Aeroporto> post = rest.postForEntity(url("/api/v1/aeroportos"), a, Aeroporto.class);
        assertEquals(201, post.getStatusCodeValue());

        // GET
        ResponseEntity<Aeroporto> get = rest.getForEntity(url("/api/v1/aeroportos/ZZZ"), Aeroporto.class);
        assertEquals(200, get.getStatusCodeValue());

        // PUT
        Aeroporto atualizacao = new Aeroporto();
        atualizacao.setNomeAeroporto("Alterado");

        HttpEntity<Aeroporto> entidade = new HttpEntity<>(atualizacao);
        ResponseEntity<Aeroporto> put = rest.exchange(url("/api/v1/aeroportos/ZZZ"), HttpMethod.PUT, entidade, Aeroporto.class);
        assertEquals(200, put.getStatusCodeValue());

        // DELETE
        rest.delete(url("/api/v1/aeroportos/ZZZ"));

        // GET depois do DELETE
        ResponseEntity<String> get404 = rest.getForEntity(url("/api/v1/aeroportos/ZZZ"), String.class);
        assertEquals(404, get404.getStatusCodeValue());
    }
}

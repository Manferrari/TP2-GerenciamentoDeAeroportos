package com.example.api_aeroportos;

import com.example.api_aeroportos.model.Aeroporto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AeroportoControllerIT {

    @Autowired
    private TestRestTemplate restTemplate;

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
        ResponseEntity<Aeroporto> postResponse = restTemplate.postForEntity("/api/v1/aeroportos", a, Aeroporto.class);
        assertThat(postResponse.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(postResponse.getBody()).isNotNull();
        assertThat(postResponse.getBody().getCodigoIata()).isEqualTo("ZZZ");

        // GET
        ResponseEntity<Aeroporto> getResponse = restTemplate.getForEntity("/api/v1/aeroportos/ZZZ", Aeroporto.class);
        assertThat(getResponse.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(getResponse.getBody()).isNotNull();
        assertThat(getResponse.getBody().getNomeAeroporto()).isEqualTo("Teste");

        // PUT
        Aeroporto atualizacao = new Aeroporto();
        atualizacao.setNomeAeroporto("Alterado");
        HttpEntity<Aeroporto> putRequest = new HttpEntity<>(atualizacao);
        ResponseEntity<Aeroporto> putResponse = restTemplate.exchange("/api/v1/aeroportos/ZZZ", HttpMethod.PUT, putRequest, Aeroporto.class);
        assertThat(putResponse.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(putResponse.getBody()).isNotNull();
        assertThat(putResponse.getBody().getNomeAeroporto()).isEqualTo("Alterado");

        // DELETE
        restTemplate.delete("/api/v1/aeroportos/ZZZ");

        // GET depois do DELETE
        ResponseEntity<Aeroporto> getAfterDelete = restTemplate.getForEntity("/api/v1/aeroportos/ZZZ", Aeroporto.class);
        assertThat(getAfterDelete.getStatusCode().is4xxClientError()).isTrue();
    }
}

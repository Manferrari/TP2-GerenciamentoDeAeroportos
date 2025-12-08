package com.example.api_aeroportos.controller;

import com.example.api_aeroportos.model.Aeroporto;
import com.example.api_aeroportos.service.AeroportoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/aeroportos")
public class AeroportoController {

    private final AeroportoService service;

    public AeroportoController(AeroportoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Aeroporto>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{iata}")
    public ResponseEntity<Aeroporto> buscarPorIata(@PathVariable String iata) {
        Aeroporto a = service.buscarPorIata(iata);
        return ResponseEntity.ok(a);
    }

    @PostMapping
    public ResponseEntity<Aeroporto> criar(@RequestBody Aeroporto aeroporto, UriComponentsBuilder uriBuilder) {
        Aeroporto criado = service.criar(aeroporto);
        URI uri = uriBuilder.path("/api/v1/aeroportos/{iata}").buildAndExpand(criado.getCodigoIata()).toUri();
        return ResponseEntity.created(uri).body(criado);
    }

    @PutMapping("/{iata}")
    public ResponseEntity<Aeroporto> atualizar(@PathVariable String iata, @RequestBody Aeroporto aeroporto) {
        Aeroporto atualizado = service.atualizar(iata, aeroporto);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{iata}")
    public ResponseEntity<Void> deletar(@PathVariable String iata) {
        service.excluir(iata);
        return ResponseEntity.noContent().build();
    }
}

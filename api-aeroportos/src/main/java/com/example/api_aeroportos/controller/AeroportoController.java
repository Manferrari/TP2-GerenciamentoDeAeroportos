package com.example.api_aeroportos.controller;

import com.example.api_aeroportos.model.Aeroporto;
import com.example.api_aeroportos.service.AeroportoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aeroportos")
public class AeroportoController {

    private final AeroportoService service;

    public AeroportoController(AeroportoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Aeroporto> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Aeroporto buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Aeroporto salvar(@RequestBody Aeroporto aeroporto) {
        return service.salvar(aeroporto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}

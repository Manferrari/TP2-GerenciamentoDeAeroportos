package com.example.api_aeroportos.service;

import com.example.api_aeroportos.model.Aeroporto;
import com.example.api_aeroportos.repository.AeroportoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AeroportoService {

    private final AeroportoRepository repository;

    public AeroportoService(AeroportoRepository repository) {
        this.repository = repository;
    }

    public List<Aeroporto> listarTodos() {
        return repository.findAll();
    }

    public Aeroporto salvar(Aeroporto aeroporto) {
        return repository.save(aeroporto);
    }

    public Aeroporto buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}

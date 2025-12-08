package com.example.api_aeroportos.service;

import com.example.api_aeroportos.model.Aeroporto;
import com.example.api_aeroportos.repository.AeroportoRepository;
import jakarta.validation.ValidationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AeroportoService {

    private final AeroportoRepository repository;

    public AeroportoService(AeroportoRepository repository) {
        this.repository = repository;
    }

    //Validações básicas
    private void validarAeroporto(Aeroporto aeroporto) {
        if (aeroporto.getCodigoIata() == null || aeroporto.getCodigoIata().length() != 3) {
            throw new ValidationException("O código IATA deve ter exatamente 3 letras.");
        }

        if (aeroporto.getAltitude() != null && aeroporto.getAltitude() < 0) {
            throw new ValidationException("A altitude não pode ser negativa.");
        }
    }

    //Listar todos
    public List<Aeroporto> listarTodos() {
        return repository.findAll();
    }

    //Buscar por IATA
    public Aeroporto buscarPorIata(String iata) {
        return repository.findByCodigoIata(iata)
                .orElseThrow(() -> new RuntimeException("Aeroporto não encontrado para o IATA: " + iata));
    }

    //Criar
    public Aeroporto criar(Aeroporto aeroporto) {
        validarAeroporto(aeroporto);
        return repository.save(aeroporto);
    }

    //Atualizar
    public Aeroporto atualizar(String iata, Aeroporto atualizacao) {
        Aeroporto existente = buscarPorIata(iata);

        validarAeroporto(atualizacao);

        existente.setNomeAeroporto(atualizacao.getNomeAeroporto());
        existente.setCidade(atualizacao.getCidade());
        existente.setCodigoPaisIso(atualizacao.getCodigoPaisIso());
        existente.setLatitude(atualizacao.getLatitude());
        existente.setLongitude(atualizacao.getLongitude());
        existente.setAltitude(atualizacao.getAltitude());

        return repository.save(existente);
    }

    //Deletar
    public void deletar(String iata) {
        Aeroporto aeroporto = buscarPorIata(iata);
        repository.delete(aeroporto);
    }
}

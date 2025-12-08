package com.example.api_aeroportos.service;

import com.example.api_aeroportos.exception.AeroportoNaoEncontradoException;
import com.example.api_aeroportos.model.Aeroporto;
import com.example.api_aeroportos.repository.AeroportoRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import jakarta.validation.ValidationException;
import java.util.List;

@Service
public class AeroportoService {

    private final AeroportoRepository repo;

    public AeroportoService(AeroportoRepository repo) {
        this.repo = repo;
    }

    public List<Aeroporto> listarTodos() {
        return repo.findAll();
    }

    public Aeroporto buscarPorIata(String iata) {
        if (iata == null) throw new AeroportoNaoEncontradoException("null");
        return repo.findByCodigoIata(iata.toUpperCase())
                .orElseThrow(() -> new AeroportoNaoEncontradoException(iata));
    }

    public Aeroporto criar(Aeroporto a) {
        validar(a, true);

        a.setCodigoIata(a.getCodigoIata().toUpperCase());
        if (repo.existsByCodigoIata(a.getCodigoIata())) {
            throw new DataIntegrityViolationException("codigo_iata já existe: " + a.getCodigoIata());
        }

        return repo.save(a);
    }

    public Aeroporto atualizar(String iata, Aeroporto atualizacao) {
        Aeroporto existente = buscarPorIata(iata);

        
        if (atualizacao.getCodigoIata() != null && !atualizacao.getCodigoIata().equalsIgnoreCase(iata)) {
            throw new ValidationException("Codigo IATA no body deve ser igual ao path ou omitido.");
        }

        // set campos editáveis
        if (atualizacao.getNomeAeroporto() != null) existente.setNomeAeroporto(atualizacao.getNomeAeroporto());
        if (atualizacao.getCidade() != null) existente.setCidade(atualizacao.getCidade());
        if (atualizacao.getCodigoPaisIso() != null) existente.setCodigoPaisIso(atualizacao.getCodigoPaisIso());
        if (atualizacao.getLatitude() != null) existente.setLatitude(atualizacao.getLatitude());
        if (atualizacao.getLongitude() != null) existente.setLongitude(atualizacao.getLongitude());
        if (atualizacao.getAltitude() != null) existente.setAltitude(atualizacao.getAltitude());

        validar(existente, false);
        return repo.save(existente);
    }

    public void excluir(String iata) {
        Aeroporto existente = buscarPorIata(iata);
        repo.delete(existente);
    }

    private void validar(Aeroporto a, boolean isCreate) {
        if (a == null) throw new ValidationException("Aeroporto é obrigatório.");

        String iata = a.getCodigoIata();
        if (iata == null || iata.trim().length() != 3) {
            throw new ValidationException("codigo_iata deve ter exatamente 3 letras.");
        }
        if (!iata.chars().allMatch(Character::isLetter)) {
            throw new ValidationException("codigo_iata deve conter apenas letras.");
        }

        if (a.getAltitude() != null && a.getAltitude() < 0) {
            throw new ValidationException("altitude não pode ser negativa.");
        }

        String pais = a.getCodigoPaisIso();
        if (pais != null && pais.trim().length() != 2) {
            throw new ValidationException("codigo_pais_iso deve ter 2 letras se presente.");
        }
    }
}

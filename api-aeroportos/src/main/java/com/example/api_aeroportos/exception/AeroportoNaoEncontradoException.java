package com.example.api_aeroportos.exception;

public class AeroportoNaoEncontradoException extends RuntimeException {
    public AeroportoNaoEncontradoException(String iata) {
        super("Aeroporto não encontrado para o IATA: " + iata);
    }
}

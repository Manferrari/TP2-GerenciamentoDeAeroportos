package com.example.api_aeroportos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PaisUtilsTest {

    public String obterIsoPais(String pais) {
        if (pais.equalsIgnoreCase("Brazil")) return "BR";
        if (pais.equalsIgnoreCase("United States")) return "US";
        return null;
    }

    
    @Test
    void deveRetornarISOdoBrasil() {
        assertEquals("BR", obterIsoPais("Brazil"));
    } 
}

package com.example.api_aeroportos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConversoesTest {

    public double converterPesParaMetros(double pes) {
        return pes * 0.3048;
    }

    @Test
    void deveConverterPesParaMetros() {
        assertEquals(304.8, converterPesParaMetros(1000), 0.001);
    }

    private void assertEquals(double d, double converterPesParaMetros, double e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'assertEquals'");
    }
}

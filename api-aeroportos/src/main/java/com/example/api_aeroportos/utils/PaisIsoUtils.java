package com.example.api_aeroportos.utils;

import java.util.HashMap;
import java.util.Map;

public class PaisIsoUtils {

    private static final Map<String, String> mapa = new HashMap<>();

    static {
        mapa.put("Brazil", "BR");
        mapa.put("United States", "US");
        mapa.put("Canada", "CA");
        mapa.put("Argentina", "AR");
        mapa.put("France", "FR");
        mapa.put("United Kingdom", "GB");
        
    }

    public static String obterIsoPais(String nomePais) {
        return mapa.getOrDefault(nomePais, "??");
    }
}

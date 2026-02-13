package com.aluracursos.screenmatch.principal;

import java.util.Arrays;
import java.util.List;

public class EjemploStreams {
    public void muestraEjemplo(){
        List<String> nombres = Arrays.asList("Brenda", "Luis", "Maria", "Eric", "Genesys");
        nombres.stream()
                .sorted()
                .filter(n -> n.startsWith("L"))
                .map(String::toUpperCase)
                .limit(2)
                .forEach(System.out::println);
    }
}

package com.aluracursos.screenmatch.service;

import com.aluracursos.screenmatch.model.DatosSerie;
import tools.jackson.databind.ObjectMapper;
import org.springframework.boot.json.JsonParseException;

public class ConvierteDatos implements IConvierteDatos {
    private ObjectMapper objectMapper = new ObjectMapper();


    @Override
    public <T> T obtenerDatos(String json, Class<T> clase) {
        try {
            return objectMapper.readValue(json, clase);
        }catch (JsonParseException e){
            throw new RuntimeException(e);
        }
    }
}

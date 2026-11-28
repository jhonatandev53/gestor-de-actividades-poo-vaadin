package com.example.service;

import com.example.model.Actividad;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class ActividadService {

    private final List<Actividad> actividades = new ArrayList<>();

    public void agregarActividad(Actividad actividad){
        if (actividad == null){
            return;
        }
        if (actividad.getTitulo() == null || actividad.getTitulo().trim().isEmpty()){
            return;
        }

        actividades.add(actividad);
    }

    public List<Actividad> listarActividades(){
        return new ArrayList<>(actividades);
    }

    public List<Actividad> buscarPorTitulo(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return listarActividades();
        }

        String filtro = texto.trim().toLowerCase(Locale.ROOT);
        List<Actividad> resultados = new ArrayList<>();

        for (Actividad actividad : actividades) {
            String titulo = actividad.getTitulo();
            if (titulo != null && titulo.toLowerCase(Locale.ROOT).contains(filtro)) {
                resultados.add(actividad);
            }
        }
        return resultados;
    }
}

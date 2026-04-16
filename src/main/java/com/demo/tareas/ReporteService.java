package com.demo.tareas;

import org.springframework.stereotype.Service;

@Service("reporteService")
public class ReporteService implements ReporteInterface{

    @Override
    public String enviarReporte(String mensaje) {
        return mensaje;
    }
}

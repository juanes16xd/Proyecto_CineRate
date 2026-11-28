package com.example.CineRate;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class ValoracionService {

    private final ValoracionRepository repositorio;

    public ValoracionService(ValoracionRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Valoracion> obtenerTodas() {
        return repositorio.findAll();
    }

    public List<Valoracion> obtenerPorPelicula(Long peliculaId) {
        return repositorio.findByPeliculaId(peliculaId);
    }

    public Valoracion registrar(Valoracion valoracion) {
        if (valoracion.getPeliculaId() == null
                || valoracion.getPeliculaId() <= 0
                || valoracion.getTipoVotante() == null) {
            throw new IllegalArgumentException("Datos de valoracion invalidos");
        }

        String tipo = valoracion.getTipoVotante().toUpperCase();

        if (!tipo.equals("AUDIENCIA") && !tipo.equals("CRITICA")) {
            throw new IllegalArgumentException("El tipo debe ser AUDIENCIA o CRITICA");
        }

        valoracion.setTipoVotante(tipo);
        return repositorio.save(valoracion);
    }

    public Map<String, Object> obtenerResumen(Long peliculaId) {
        List<Valoracion> votos = repositorio.findByPeliculaId(peliculaId);

        Map<String, Object> resumen = new LinkedHashMap<>();
        resumen.put("peliculaId", peliculaId);
        resumen.put("audiencia", calcularPorcentaje(votos, "AUDIENCIA"));
        resumen.put("critica", calcularPorcentaje(votos, "CRITICA"));
        return resumen;
    }

    private Map<String, Object> calcularPorcentaje(List<Valoracion> votos, String tipo) {
        long total = votos.stream()
                .filter(v -> v.getTipoVotante().equals(tipo))
                .count();

        long positivos = votos.stream()
                .filter(v -> v.getTipoVotante().equals(tipo))
                .filter(Valoracion::isPositiva)
                .count();

        double porcentaje = total == 0
                ? 0.0
                : positivos * 100.0 / total;

        Map<String, Object> resultado = new LinkedHashMap<>();
        resultado.put("votosTotales", total);
        resultado.put("votosPositivos", positivos);
        resultado.put("porcentajeAprobacion", Math.round(porcentaje * 100.0) / 100.0);
        return resultado;
    }
}

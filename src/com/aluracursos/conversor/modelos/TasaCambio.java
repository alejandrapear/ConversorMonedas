package com.aluracursos.conversor.modelos;

public record TasaCambio(
        String result,
        String base_code,
        String target_code,
        double conversion_rate
) {
}

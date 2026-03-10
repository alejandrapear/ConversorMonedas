package com.aluracursos.conversor.modelos;

public enum Moneda {
    ARS ("Peso Argentino"),
    BRL ("Real brasileño"),
    CLP ("Peso Chileno"),
    BOB ("Boliviano boliviano"),
    MXN ("Peso mexicano"),
    USD ("Dolar estadounidense");

    private final String nombreCompleto;

    Moneda(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;

    }

    public String getNombreCompleto() {
        return nombreCompleto;

    }
    @Override
    public String toString() {
        return this.name() + " - " + this.nombreCompleto;

    }

}

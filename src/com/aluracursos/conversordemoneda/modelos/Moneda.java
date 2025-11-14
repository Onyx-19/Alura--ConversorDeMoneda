package com.aluracursos.conversordemoneda.metodos;

public class Moneda {
    private String monedaInicial;
    private String monedaAConvertir;

    public Moneda(String monedaInicial, String monedaConvertida) {
        this.monedaInicial = monedaInicial;
        this.monedaAConvertir = monedaConvertida;
    }

    public String getMonedaInicial() {
        return monedaInicial;
    }

    public void setMonedaInicial(String monedaInicial) {
        this.monedaInicial = monedaInicial;
    }

    public String getMonedaAConvertir() {
        return monedaAConvertir;
    }

    public void setMonedaAConvertir(String monedaAConvertir) {
        this.monedaAConvertir = monedaAConvertir;
    }
}

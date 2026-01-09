package es.fplumara.dam1.museo;

import java.time.LocalDate;

public class EntradaVIP extends Entrada implements Descontable.ConAccesoRapido {

    private String zonaVIP;
    private int nivelPrioridad;

    public EntradaVIP(String zonaVIP, int nivelPrioridad) {
        this.zonaVIP = zonaVIP;
        this.nivelPrioridad = nivelPrioridad;
    }

    public String getZonaVIP() {
        return zonaVIP;
    }

    public void setZonaVIP(String zonaVIP) {
        this.zonaVIP = zonaVIP;
    }

    public int getNivelPrioridad() {
        return nivelPrioridad;
    }

    public void setNivelPrioridad(int nivelPrioridad) {
        this.nivelPrioridad = nivelPrioridad;
    }
}

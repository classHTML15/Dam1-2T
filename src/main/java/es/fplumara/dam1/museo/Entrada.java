package es.fplumara.dam1.museo;

import java.time.LocalDate;

public abstract class Entrada {

    private String id;
    private Double precioBase;
    private LocalDate fecha;

    public Entrada(String id, Double precioBase, LocalDate fecha) {
        this.id = id;
        this.precioBase = precioBase;
        this.fecha = fecha;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(Double precioBase) {
        this.precioBase = precioBase;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    abstract double precioFinal();

    abstract String Descripcion();

}

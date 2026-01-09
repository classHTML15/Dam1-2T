package es.fplumara.dam1.museo;

import java.time.LocalDate;

public class EntradaGeneral extends Entrada{
    public EntradaGeneral(String id, Double precioBase, LocalDate fecha) {
        super(id, precioBase, fecha);
    }

    @Override
    public double precioFinal() {
        return 0;
    }

    @Override
    public String Descripcion() {
        return "";
    }

    String id;
    Double precioBase;
    LocalDate fecha;
}

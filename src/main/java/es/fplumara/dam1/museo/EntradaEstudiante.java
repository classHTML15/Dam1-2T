package es.fplumara.dam1.museo;

import java.time.LocalDate;

public class EntradaEstudiante extends Entrada implements Descontable{

    String id;
    Double precioBase;
    LocalDate fecha;
    String centroEducativo;
}

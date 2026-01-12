package es.fplumara.dam1.restaurante;

public class Ensalada extends ProductoMenu implements Personalizable {

    private String id;
    private String nombre;
    private Double precioBase;
    private String tamanio;

    public Ensalada(String id, String nombre, Double precioBase, String tamanio) {
        super(id, nombre, precioBase);
        this.tamanio = tamanio;
    }


    @Override
    public double precioFinal() {
        return 0;
    }

    @Override
    public String ticketLine() {
        return "";
    }
}


public class Ensalada extends ProductoMenu implements AptoPara {

    private String id;
    private String nombre;
    private Double precioBase;
    private String tamanio;

    public Ensalada(String id, String nombre, Double precioBase, String tamanio) {
        super(id, nombre, precioBase);
        this.tamanio = tamanio;
    }


    @Override
    public double precioFinal() {
        return 0;
    }

    @Override
    public String ticketLine() {
        return "";
    }
}

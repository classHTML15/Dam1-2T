package es.fplumara.dam1.restaurante;

public class Postre extends ProductoMenu {

    private String id;
    private String nombre;
    private double precioBase;
    private boolean esCasero;

    public Postre(String id, String nombre, Double precioBase, String id1, String nombre1, double precioBase1, boolean esCasero) {
        super(id, nombre, precioBase);
        this.esCasero = esCasero;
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

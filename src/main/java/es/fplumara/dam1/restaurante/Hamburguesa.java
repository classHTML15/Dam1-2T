package es.fplumara.dam1.restaurante;


public class Hamburguesa extends ProductoMenu implements Personalizable {

    private String id;
    private String nombre;
    private double precioBase;
    private String tipoCarne;

    public Hamburguesa(String id, String nombre, double precioBase, String tipoCarne) {
        super(id, nombre, precioBase);
        this.tipoCarne = tipoCarne;

        if(tipoCarne==null || tipoCarne.isBlank()) {
            throw new IllegalArgumentException("Carne no valida");
        }
    }


    public void aniadirExtra(String nombre, double coste) {
        Personalizable.super.aniadirExtra(nombre, coste);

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

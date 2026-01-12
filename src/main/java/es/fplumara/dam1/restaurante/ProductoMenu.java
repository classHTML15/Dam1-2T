package es.fplumara.dam1.restaurante;

public abstract class ProductoMenu {

    private String id;
    private String nombre;
    private double precioBase;

    public ProductoMenu(String id, String nombre, double precioBase) {

        if(id==null || id.isBlank()) {
            throw new IllegalArgumentException("Id no valido");
        }
        if(nombre==null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no valido");
        }
        if(precioBase <= 0) {
            throw new IllegalArgumentException("El precio no es correcto");
        }

        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }


    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public abstract double precioFinal();

    public abstract String ticketLine();


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecioBase() {
        return precioBase;
    }
}

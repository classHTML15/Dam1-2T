package es.fplumara.dam1.restaurante;

public interface Personalizable {

    default void aniadirExtra(String nombre, double coste) {
        if(nombre==null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre no valido");
        }

        if (coste<0) {
            throw new IllegalArgumentException("El coste no es correcto");
        }
    }
}

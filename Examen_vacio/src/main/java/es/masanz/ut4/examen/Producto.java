package es.masanz.ut4.examen;

import java.util.Random;

public class Producto {
    private String nombre;
    private int stock;


    Random generador = new Random();


    public Producto(String nombre, int stock) {
        this.nombre = Util.obeternerPalabraAleatoria(Util.GENERO);

        int numeroRandom = generador.nextInt(5,11);
        this.stock = numeroRandom;
    }
// region getter y setter
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
// endregion
}

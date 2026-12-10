package es.masanz.ut4.examen;

public class Cliente {
    private String nombre;
    private String apellido;
    private Producto compra1;
    private Producto compra2;
    private Producto compra3;


    public Cliente(String nombre, String apellido) {
        this.nombre = Util.obeternerPalabraAleatoria(Util.NOMBRES);
        this.apellido =  Util.obeternerPalabraAleatoria(Util.APELLIDOS);
    }

    public String comprar (){
        

        return " ";
    }
}

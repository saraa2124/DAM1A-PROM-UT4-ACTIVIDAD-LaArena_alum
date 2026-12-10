package edu.masanz.da.ut4.app;

import edu.masanz.da.ut4.gui.GUI;
import edu.masanz.da.ut4.model.Partida;
import edu.masanz.da.ut4.utils.Utils;

public class Main {
    public static void main(String[] args) {

        //crea la palabra aleatoria que va a tener la partida
        String palabraAleatoria = Utils.generadorPalabra();
        //imprime las instrucciones
        GUI.intruciones();
        // creo la partida vacia
        Partida ahorcado = new Partida();

        // pone la palabra alaeatoria al ahordcado
        ahorcado.setPalabraAleatoria(palabraAleatoria);
        // enseña los carcateres que tiene que tener
        GUI.mostrarMensaje(ahorcado.lineas());


        while (ahorcado.getINTENTOS() > 0) {
            System.out.println(ahorcado.getListaDeErrores() );
            System.out.println(GUI.AMARILLO + "Te quedan: " + ahorcado.getINTENTOS() + " intentos");
            //Guarda la letra del usuario
            String letras = GUI.introduceCaracter();
            //le pone la letra al ahorcado
            ahorcado.setLetraUsuario(letras);
            GUI.mostrarMensaje(ahorcado.contiene(letras));
            if (ahorcado.isGanada()) {
                break;
            }
        }
        if (ahorcado.isGanada()) {
            GUI.mostrarMensaje(GUI.VERDE + "[ Felicidades!! Has GANADO! ]");
        } else {
            GUI.mostrarMensaje("La palabra era: " + GUI.ROJO +  "[ "+ ahorcado.getPalabraAleatoria() + " ]" + GUI.RESET + GUI.MAGENTA + " [ Has Perdido... ]");

        }

    }
}

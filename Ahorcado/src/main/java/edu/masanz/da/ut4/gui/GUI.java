package edu.masanz.da.ut4.gui;

import edu.masanz.da.ut4.model.Partida;

import java.util.Scanner;

public class GUI {
    static Scanner scanner = new Scanner(System.in);
    Partida partida = new Partida();
    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CIAN = "\u001B[36m";
    public static final String BLANCO = "\u001B[37m";
    public static final String SEPARADOR = AZUL+"**************************************************************"+RESET;


    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static void intruciones (){
        mostrarMensaje("--------------------- AHORCADO ---------------------\n" +
               SEPARADOR +" \n "+ "Adivina la palabra  escribiendo una letra por turno.\n" +
                " Tienes 8 intentos" + ": si fallas 8 veces, pierdes Suerte!"
                +" \n " +SEPARADOR);


    }


    public static String introduceCaracter() {
        String contiene = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
        String palabra ="";
        do {
             mostrarMensaje(MAGENTA + "Introduce la letra:");
             palabra = scanner.nextLine().toUpperCase();
            if (palabra.isBlank()) {
                mostrarMensaje(ROJO + "El caracter NO puede estar vacio");
            } else if (palabra.length() != 1) {
                mostrarMensaje(ROJO + "Introduce un SOLO caracter");
            } else if (!contiene.contains(palabra)) {
               mostrarMensaje(ROJO +"NO se permite este caracter");
            }
        }

        while (palabra.isBlank()|| palabra.length() != 1 ||!contiene.contains(palabra));
        return palabra;
    }



}

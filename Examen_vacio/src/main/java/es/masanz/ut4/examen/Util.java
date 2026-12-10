package es.masanz.ut4.examen;

import java.util.Random;

public class Util {

    public static final String GENERO = "Chuleton Morcilla Solomiyo Costilla Entrecot";
    public static final String NOMBRES = "Javier Noelia Martin Adrian Yandri Andres Elvira Sergio Thalia Maksim Khaled Endika Jimena Alvaro Ainhoa Brayan";
    public static final String APELLIDOS = "Baner Stark Roger Poter Jones Smith Coper Snake Miler";

    public static void main(String[] args) {
        System.out.println(contarPalabras(GENERO ));
        System.out.println(longitudpalabras(GENERO));
    }

    public static String obeternerPalabraAleatoria(String txt) {
        Random generador = new Random();
        int numPalabras = contarPalabras(txt);
        int numLongitud = longitudpalabras(txt);

        int numRandom = generador.nextInt(0, numPalabras);
        int inico =(numLongitud+1)* numRandom;
        int ultimo = (numLongitud +1)* numRandom + numLongitud;

        String palabra = txt.substring(inico, ultimo);

        return palabra;


    }

    public static int longitudpalabras(String txt){

        int numLetras = 0;
        for (int i = 0; i < txt.length(); i++) {
            char c = txt.charAt(i);
            if (c == ' ') {
               return numLetras;
            }
            numLetras++;
        }


        return numLetras;

    }




    public static  int contarPalabras(String txt){

            if (txt.isBlank()) {
                return 0;
            }
            int n = 0;
            for (int i = 0; i < txt.length(); i++) {
                char c = txt.charAt(i);
                if (c == ' ') {
                    n++;
                }
            }

            return n + 1;
        }






}

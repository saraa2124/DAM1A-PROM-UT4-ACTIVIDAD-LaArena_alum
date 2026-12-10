package edu.masanz.da.ut4.utils;

import java.util.Random;

public class Utils {
    public static String texto = "ARQUITECTURA LABERINTO CONSTELACION PENINSULA ECLIPSE" +
            " HIPOTESIS ALGORITMO ESTRATEGIA DIMENSION FRAGMENTO" +
            " MAGNITUD VELOCIDAD GRAVEDAD ATMOSFERA HORIZONTE" +
            " CRISTAL MINERAL FOSIL VOLCAN GLACIAR DESIERTO SELVA" +
            " OCEANO CONTINENTE CORDILLERA CATARATA ACANTILADO" +
            " FENOMENO PARTICULA MOLECULA ATOMO CELULA ORGANISMO" +
            " UNIVERSO GALAXIA NEBULOSA SATELITE PLANETARIO ORBITA" +
            " ELECTRICIDAD RADIACION ENERGIA FRECUENCIA LONGITUD" +
            " INSTRUMENTO MECANISMO DISPOSITIVO CIRCUITO COMPONENTE" +
            " COMPUTADORA PROCESADOR MEMORIA SISTEMA PROGRAMA CODIGO" +
            " INVESTIGACION EXPERIMENTO CONCLUSION EVIDENCIA TEORIA" +
            " CIVILIZACION MONUMENTO ESCULTURA ARQUEOLOGIA HISTORIA" +
            " DEMOCRACIA SOBERANIA CONSTITUCION LEGISLACION JUSTICIA" +
            " FILOSOFIA PSICOLOGIA SOCIOLOGIA LINGUISTICA LITERATURA" +
            " PERSPECTIVA ABSTRACCION COMPLEJIDAD CONTRADICCION" +
            " PERSEVERANCIA RESPONSABILIDAD INDEPENDENCIA CONOCIMIENTO";

    public static String generadorPalabra() {
        String palabra = "";

        Random generador = new Random();
        int cantP = contarPalabras();
        int numP = generador.nextInt(cantP);

        int inicial = 0;
        int ultimo = 0;
        int contador = 0;
        boolean esUltimo = false;

        //repasamos la cadena de texto con las palabras
        for (int i = 0; i < texto.length(); i++) {

            //si encuentra un espacio lo suma
            if (texto.charAt(i) == ' ') {
                contador++;
            }
            // si el contador es igual al numero de la palabra, el texto es " " y si el numero no es 0
            //el inicial se cambia, si no el inicial valdra 0 así cuenta la primera palabra
            //el inicial es esa puntacion (+1 ya que si no contaria el espacio)
            if (contador == numP && numP != 0 && texto.charAt(i) == ' '){

                // Sumamos 1 a i para saltarnos el espacio
                // y situarnos en la primera letra de la palabra.
                inicial = i+1;
            }

            //para sacar el ultimo primero comprobamos que sea un espacio en blanco
            //que la i sea más grande que inicial (así no pilla ese espacio en blanco)
            //y sumamos 1 al numP ya que necesitamos encontrar el espacio que está despues de la palabra.
            if (texto.charAt(i) == ' ' && i > inicial  && contador == numP+1){
                ultimo = i;
                palabra = texto.substring(inicial, ultimo);
                //asi el if de abajo no se activa
                esUltimo = true;
                break;
            }

        }
        // asi si llega a la ultima palabra ya se sabe cual es el inico
        if (!esUltimo){
            palabra = texto.substring(inicial);
        }
        return palabra;
    }

    private static int contarPalabras() {
        if (texto.isBlank()) {
            return 0;
        }
        int n = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == ' ') {
                n++;
            }
        }

        return n + 1;
    }

}

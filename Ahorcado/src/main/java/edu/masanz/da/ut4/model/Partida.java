package edu.masanz.da.ut4.model;

import edu.masanz.da.ut4.gui.GUI;

import java.util.stream.Stream;

public class Partida {

    public boolean ganada;
    private int INTENTOS = 8;
    private String letraUsuario;
    private String palabraAleatoria;
    private String palabraFinal;
    private String listaDeErrores = GUI.BLANCO + "Letras erroneas:" +GUI.RESET;


    public Partida(String letraUsuario, String palabraAleatoria) {
        this.letraUsuario = letraUsuario;
        this.palabraAleatoria = palabraAleatoria;
        this.palabraFinal = lineas();
    }

    public Partida() {
    }


    // region getters y setters
    public int getINTENTOS() {
        return INTENTOS;
    }


    public boolean isGanada() {
        return palabraFinal.equals(palabraAleatoria);

    }

    public void setGanada(boolean ganada) {
        this.ganada = ganada;
    }

    public String getPalabraAleatoria() {
        return palabraAleatoria;
    }

    public void setPalabraAleatoria(String palabraAleatoria) {
        this.palabraAleatoria = palabraAleatoria;
    }

    public String getLetraUsuario() {
        return letraUsuario;
    }

    public void setLetraUsuario(String letraUsuario) {
        this.letraUsuario = letraUsuario;
    }

    public String getPalabraFinal() {
        return palabraFinal;
    }

    public void setPalabraFinal(String palabraFinal) {
        this.palabraFinal = palabraFinal;
    }

    public String getListaDeErrores() {
        return listaDeErrores;
    }
    // endregion

// impirme "_" dependiendo de los caracteres que tenga la palabra aleatoria
    public String lineas() {
        palabraFinal = "";
        int cantP = palabraAleatoria.length();
        for (int i = 0; i < cantP; i++) {
            palabraFinal += "_";
        }
        return palabraFinal;
    }


    public String contiene(String letraUsuario) {

        //avisa si la letra ya esta puesta, o si ya esta puesta o si ya esta en la lista de errores
        if (palabraFinal.contains(letraUsuario) || listaDeErrores.substring(16).contains(letraUsuario)){
            System.out.println(GUI.CIAN + "[ LA LETRA YA ESTA EN USO ]" + GUI.RESET);
            return palabraFinal;
        }
        //si la letra esta se añade a las lineas (sustituimos la lienas)
        if (palabraAleatoria.contains(letraUsuario)) {
            for (int i = 0; i < palabraAleatoria.length(); i++) {
                if (letraUsuario.charAt(0) == palabraAleatoria.charAt(i)) {
                    palabraFinal = palabraFinal.substring(0, i) + palabraAleatoria.charAt(i) + palabraFinal.substring(i + 1);
                }
            }
        } else {
            //si no esta restamos un intento y añadimos la letra a los errores
            listaDeErrores += GUI.ROJO + " " + letraUsuario + GUI.RESET;
            INTENTOS--;
        }
        return palabraFinal;
    }


}

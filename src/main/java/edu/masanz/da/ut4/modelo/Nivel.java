package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

import java.nio.channels.Pipe;

public class Nivel {

    private String titulo;
    private int numNivel;
    private String nivelInicial;
    private String nivelActual;
    private Personaje personaje;
    private int numMovimientos;

    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        this.numNivel = numNivel;
        this.nivelInicial = nivel;
        this.nivelActual = nivel;
        this.personaje = buscarPersonaje();
        if (this.personaje == null) {
            throw new RuntimeException();
        }
    }

    public Personaje buscarPersonaje() {
        for (int fila = 0; fila < getFilas(); fila++) {
            for (int columna = 0; columna < getColumnas(); columna++) {
                if (obtenerCasilla(fila, columna).equals(Const.JUGADOR)) {
                    return this.personaje = new Personaje(fila, columna);
                }
            }
        }
        return null;
    }

    /**
     * Metodo para conocer la posición del personaje sin conocer el número de filas ni de columnas.
     *
     * @return Devuelve un personaje situado en la primera casilla J del tablero actual, o null si no encuentra ninguna.
     */
    public Personaje buscarPersonajePlus() {
        int fila = 0;
        int columna = 0;
        for (int posicion = 0; posicion < nivelActual.length(); posicion++) {

            String casilla = nivelActual.charAt(posicion) + "";
            if (casilla.equals("\n")) {
                fila++;
                columna = 0;
                continue;
            }
            if (casilla.equals(Const.JUGADOR)) {
                return this.personaje = new Personaje(fila, columna);
            }
            columna++;
        }
        return this.personaje;
    }

    public String obtenerCasilla(int fila, int columna) {
        int row = 0;
        int column = 0;
        for (int posicion = 0; posicion < nivelActual.length(); posicion++) {
            String casilla = nivelActual.charAt(posicion) + "";
            if (casilla.equals("\n")) {
                row++;
                column = 0;
                continue;
            }
            if (fila == row && columna == column) {
                return casilla;
            }
            column++;
        }
        return null;
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
        int row = 0;
        int column = 0;
        for (int posicion = 0; posicion < nivelActual.length(); posicion++) {
            String character = nivelActual.charAt(posicion) + "";
            if (character.equals("\n")) {
                row++;
                column = 0;
                continue;
            }
            if (fila == row && columna == column) {
                nivelActual = nivelActual.substring(0, posicion) + casilla + nivelActual.substring(posicion + 1);
            }
            column++;
        }
    }

    public boolean contiene(int fila, int columna) {
        return (fila >= 0 && fila < getFilas()) && (columna >= 0 && columna < getColumnas());
    }

    public int getFilas() {
        int fila = 1;
        for (int posicion = 0; posicion < nivelActual.length(); posicion++) {
            String casilla = nivelActual.charAt(posicion) + "";
            if (casilla.equals("\n")) {
                fila++;
            }
        }
        return fila;
    }

    public int getColumnas() {
        int columna = 0;
        for (int posicion = 0; posicion < nivelActual.length(); posicion++) {
            String casilla = nivelActual.charAt(posicion) + "";
            if (casilla.equals("\n")) {
                break;
            }
            columna++;
        }
        return columna;
    }

    public boolean estaTerminada() {
        return !nivelActual.contains(Const.PIEDRA);
    }
// ToDo 1: Permite al personaje colocarse sobre la casilla destino, sin eliminarla al salir.
    public boolean mover(String accion) {
        int filaP = personaje.getFila();
        int columnaP = personaje.getColumna();
        int filaSig = filaP;
        int columnaSig = columnaP;
        int filaPost = filaP;
        int columnaPost = columnaP;
        switch (accion) {
            case "W" -> {
                filaSig--;
                filaPost = filaSig - 1;
            }
            case "A" -> {
                columnaSig--;
                columnaPost = columnaSig - 1;
            }
            case "S" -> {
                filaSig++;
                filaPost = filaSig + 1;
            }
            case "D" -> {
                columnaSig++;
                columnaPost = columnaSig + 1;
            }
        }

        String casillaIn = obtenerCasilla(filaP,columnaP);
        String casillaSig = obtenerCasilla(filaSig, columnaSig);
        String casillaPost = obtenerCasilla(filaPost, columnaPost);

        // Rechaza el movimiento si no cumple los requisitos generales.
        if (estaTerminada() || accion == null || accion.length() != 1 || !contiene(filaSig, columnaSig)) {
            return false;
        }

        // Rechaza el movimiento si la casilla destino no es válida.
        switch (casillaSig) {
            case Const.COLOCADA, Const.OBSTACULO, Const.HOYO -> {
                return false;
            }
            // Si la casilla destino está libre.
            case Const.LIBRE -> {
                modificarCasilla(filaSig, columnaSig, Const.JUGADOR);
                modificarCasilla(filaP, columnaP, Const.LIBRE);
                personaje.setFila(filaSig);
                personaje.setColumna(columnaSig);
            }
            // Si la casilla destino es el destino.
            case Const.DESTINO -> {
                modificarCasilla(filaSig, columnaSig, Const.SUPERPUESTO);
                modificarCasilla(filaP, columnaP, Const.LIBRE);
                personaje.setFila(filaSig);
                personaje.setColumna(columnaSig);
            }
            // Si la casilla destino es una piedra.
            case Const.PIEDRA -> {
                // Rechaza el movimiento si la siguiente casilla al destino no es válida.
                if (casillaPost == null || casillaPost.equals(Const.PIEDRA) || casillaPost.equals(Const.COLOCADA) || casillaPost.equals(Const.ENEMGIO) || casillaPost.equals(Const.OBSTACULO)) {
                    return false;
                }
                if (casillaPost.equals(Const.LIBRE)) {
                    modificarCasilla(filaPost, columnaPost, Const.PIEDRA);

                } else if (casillaPost.equals(Const.DESTINO)) {
                    modificarCasilla(filaPost, columnaPost, Const.COLOCADA);
                }
                // Comprueba si la piedra cae en algún hoyo.
                else if (Const.HOYO.equals(casillaPost)){
                    GUI.nuevaLinea();
                    GUI.mostrarMensaje(GUI.ROJO+"La piedra ha caído en un hoyo."+GUI.RESET);
                    reiniciar();
                    return false;
                }
                modificarCasilla(filaSig, columnaSig, Const.JUGADOR);
                modificarCasilla(filaP, columnaP, Const.LIBRE);
                personaje.setFila(filaSig);
                personaje.setColumna(columnaSig);
            }
        }
        // Cuando el jugador abandone el destino, este debe volver a ser visible.
        if (casillaIn.equals(Const.SUPERPUESTO)){
            modificarCasilla(filaP,columnaP,Const.DESTINO);
        }
        // Comprueba si existe algún enemigo en sus casillas adyacentes.
        int fila = personaje.getFila();
        int columna = personaje.getColumna();
        String top = obtenerCasilla(fila-1,columna);
        String bottom = obtenerCasilla(fila+1,columna);
        String left = obtenerCasilla(fila,columna-1);
        String right = obtenerCasilla(fila,columna+1);
        if (Const.ENEMGIO.equals(top) || Const.ENEMGIO.equals(bottom) || Const.ENEMGIO.equals(left) || Const.ENEMGIO.equals(right)){
            GUI.nuevaLinea();
            GUI.mostrarMensaje(GUI.ROJO+"El jugador ha sido eliminado por el Enemigo."+GUI.RESET);
            reiniciar();
            return false;
        }
        return true;
    }

    public void mostrarMapa() {
        GUI.nuevaLinea();
        for (int fila = 0; fila < getFilas(); fila++) {
            for (int columna = 0; columna < getColumnas(); columna++) {
                GUI.mostrarCasilla(obtenerCasilla(fila, columna));
            }
            GUI.nuevaLinea();
        }
    }

// ToDo 2: Llevar un control de los movimientos dentro de cada nivel.
    public void gestionarAccion(String accion) {
        switch (accion) {
            case "W", "A", "S", "D" -> {
                if (mover(accion)) {
                    numMovimientos++;
                    GUI.mostrarMensaje("("+numMovimientos+"). Te has desplazado a la fila " + personaje.getFila() + ", columna " + personaje.getColumna() + ".");
                }
            }
            case "0" -> {

            }
            default -> {
                GUI.mostrarMensaje("Acción desconocida.");
            }
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {
        nivelActual = nivelInicial;
        buscarPersonaje();
        numMovimientos = 0;
    }

    public void siguienteNivel() {
        Nivel nivel = Util.generarNivel(numNivel + 1);
        this.titulo = nivel.getTitulo();
        this.numNivel = nivel.getNumNivel();
        this.nivelInicial = nivel.getNivelInicial();
        this.nivelActual = nivel.getNivelInicial();
        this.personaje = nivel.buscarPersonaje();
        // Al cambiar de nivel se reinicia el contador de movimientos.
        this.numMovimientos = 0;
        if (this.personaje == null) {
            throw new RuntimeException();
        }
    }

    public int getNumNivel() {
        return numNivel;
    }

    public String getNivelInicial() {
        return nivelInicial;
    }
}

package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

public class Util {

    public static Nivel generarNivel(int n) {

        String niveles = Const.NIVELES;

        int fila = 0;
        int numNiveles = 0;
        int antesDeTitulo = 0;
        int despuesDeTitulo = -1;
        int despuesDeTablero = niveles.length();

        for (int posicion = 0; posicion < niveles.length(); posicion++) {
            String casilla = niveles.charAt(posicion) + "";
            if (casilla.equals("-")) {
                numNiveles++;
                posicion += 3;
                continue;
            }
            // Solo realizamos las operaciones si nos encontramos en el nivel indicado.
            if (numNiveles == n) {
                // Dentro del nivel tendremos un control sobre en que fila estamos.
                if (casilla.equals("\n")) {
                    fila++;
                }
                // Obtención del título.
                try {
                    if (niveles.charAt(posicion - 2) == '-') {
                        antesDeTitulo = posicion;
                    }
                } catch (Exception e) {
                    antesDeTitulo = 0;
                }
                if (casilla.equals("\n") && fila == 1) {
                    despuesDeTitulo = posicion;
                }
                // Obtención del tablero.
                try {
                    if (casilla.equals("\n") && niveles.charAt(posicion + 1) == '-') {
                        despuesDeTablero = posicion;
                    }
                } catch (Exception e) {
                    despuesDeTablero = niveles.length() - 1;
                }
            }
        }

        int antesDeTablero = despuesDeTitulo + 1;
        String titulo = niveles.substring(antesDeTitulo, despuesDeTitulo);
        String tablero = niveles.substring(antesDeTablero, despuesDeTablero);

        return new Nivel(titulo, tablero, n);
    }

    public static int getTotalNiveles() {
        String niveles = Const.NIVELES;
        int numNiveles = 1;
        for (int posicion = 0; posicion < niveles.length(); posicion++) {
            String casilla = niveles.charAt(posicion) + "";
            if (casilla.equals("-")) {
                numNiveles++;
                posicion += 2;
            }
        }
        return numNiveles;
    }
}

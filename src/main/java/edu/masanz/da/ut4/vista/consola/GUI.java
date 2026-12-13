package edu.masanz.da.ut4.vista.consola;

import java.util.Scanner;

public class GUI {

    public static void mostrarTitulo() {
        mostrarMensaje("PROYECTO UT4");
    }

    public static void mostrarMenu() {
        mostrarMensaje("Opciones disponibles:\n" +
                "    W. Mover arriba\n" +
                "    A. Mover izquierda\n" +
                "    S. Mover abajo\n" +
                "    D. Mover derecha\n" +
                "    0. Salir");
    }

    public static void mostrarCasilla(String simbolo) {
        // TODO 01: Imprime una casilla entre corchetes, sin salto de línea. Permite aplicar los colores ANSI de la presentación de consola.
        System.out.print("[" + simbolo + "]");
    }

    public static void nuevaLinea() {
        System.out.println();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static String pedirAccion() {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce una acción: ");
        String accion = teclado.nextLine().toUpperCase();
        if (accion.isBlank()) {
            return "0";
        }
        return accion;
    }
}

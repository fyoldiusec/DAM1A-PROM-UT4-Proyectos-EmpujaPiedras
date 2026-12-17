package edu.masanz.da.ut4.vista.consola;

import edu.masanz.da.ut4.conf.Const;

import java.util.Scanner;

public class GUI {

    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CIAN = "\u001B[36m";
    public static final String BLANCO = "\u001B[37m";
    public static final String NARANJA = "\u001B[38;5;208m";
    public static final String MARRON = "\u001B[38;5;130m";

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

// ToDo 3.1: Asignar un color representativo a cada nueva función.
    public static void mostrarCasilla(String simbolo) {
        switch (simbolo) {
            case Const.JUGADOR -> {
                System.out.print("[" + AZUL + simbolo + RESET + "]");
            }
            case Const.PIEDRA -> {
                System.out.print("[" + MAGENTA + simbolo + RESET + "]");
            }
            case Const.DESTINO -> {
                System.out.print("[" + ROJO + simbolo + RESET + "]");
            }
            case Const.COLOCADA -> {
                System.out.print("[" + VERDE + simbolo + RESET + "]");
            }
            case Const.SUPERPUESTO -> {
                System.out.print("[" + AMARILLO + Const.JUGADOR + RESET + "]");
            }
            case Const.ENEMGIO -> {
                System.out.print("[" + NARANJA + simbolo + RESET + "]");
            }
            case Const.OBSTACULO -> {
                System.out.print("[" + MARRON + simbolo + RESET + "]");
            }
            case Const.HOYO -> {
                System.out.print("   ");
            }
            default -> {
                System.out.print("[" + simbolo + "]");
            }
        }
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

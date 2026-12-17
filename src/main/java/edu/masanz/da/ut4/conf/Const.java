package edu.masanz.da.ut4.conf;

public class Const {

// ToDo 3: Si el jugador toca a un ENEMIGO, el nivel se reinicia.
//  La piedra no podrá atravesar un OBSTACULO.
//  Si la piedra cae en un HOYO, el nivel se reinicia.
    public static final String JUGADOR = "J";
    public static final String PIEDRA = "P";
    public static final String DESTINO = "D";
    public static final String LIBRE = ".";
    public static final String COLOCADA = "*";
    public static final String SUPERPUESTO = "+";
    public static final String ENEMGIO = "E";
    public static final String OBSTACULO = "#";
    public static final String HOYO = "O";

// ToDo 4: Añadir nuevos niveles empleando las nuevas funciones.
    public static final String NIVELES =
            "Primer empuje\n"
            + "......\n"
            + "......\n"
            + ".JP.D.\n"
            + "......\n"
            + "......\n"
            + "---\n"
            + "Dos entregas\n"
            + ".......\n"
            + ".......\n"
            + ".JP..D.\n"
            + "....PD.\n"
            + ".......\n"
            + ".......\n"
            + "---\n"
            + "Tres caminos\n"
            + "........\n"
            + "........\n"
            + ".JP...D.\n"
            + "...P..D.\n"
            + ".....PD.\n"
            + "........\n"
            + "........\n"
            + "---\n"
            + "Booby Traps\n"
            + "...E....\n"
            + "..O.....\n"
            + ".JP...D.\n"
            + "..#P..DO\n"
            + "...P.O..\n"
            + ".....D..\n"
            + ".E..O...\n";
}

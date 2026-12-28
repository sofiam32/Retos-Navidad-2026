import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DIA7 {

    // Agrupa el plano del lago y la secuencia de movimientos
    private record Entrada(char[][] plano, String movimientos) {}

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica, usa "dia-7.txt"
        String ruta = "dia-7.txt";
        if (args.length > 0) {
            ruta = args[0];
        }

        Entrada entrada = leerEntrada(ruta);
        int casillasVisitadas = contarCasillasVisitadas(entrada.plano(), entrada.movimientos());

        System.out.println(casillasVisitadas);
    }

    // Lee el fichero separando el plano de movimientos
    private static Entrada leerEntrada(String ruta) throws Exception {
        List<String> filasPlano = new ArrayList<>();
        StringBuilder movimientos = new StringBuilder();
        boolean leyendoPlano = true;

        try (Scanner sc = new Scanner(new File(ruta))) {
            while (sc.hasNextLine()) {
                String linea = sc.nextLine().trim();
                if (linea.isEmpty()) {
                    leyendoPlano = false;
                } else if (leyendoPlano) {
                    filasPlano.add(linea);
                } else {
                    movimientos.append(linea);
                }
            }
        }

        char[][] plano = new char[filasPlano.size()][];
        for (int i = 0; i < filasPlano.size(); i++) {
            plano[i] = filasPlano.get(i).toCharArray();
        }

        return new Entrada(plano, movimientos.toString());
    }

    // Recorrido de Rudolph y cuenta las distintas casillas
    private static int contarCasillasVisitadas(char[][] plano, String movimientos) {
        int[] inicio = buscarInicio(plano);
        int fila = inicio[0];
        int columna = inicio[1];

        boolean[][] visitadas = new boolean[plano.length][plano[0].length];
        visitadas[fila][columna] = true;
        int total = 1;

        for (int i = 0; i < movimientos.length(); i++) {
            char dir = movimientos.charAt(i);
            int df = 0;
            int dc = 0;

            if (dir == '^') {
                df = -1;
            } else if (dir == 'v') {
                df = 1;
            } else if (dir == '<') {
                dc = -1;
            } else if (dir == '>') {
                dc = 1;
            }

            // Avanza una casilla, si es hielo -> resbala
            if (esTransitable(plano, fila + df, columna + dc)) {
                fila += df;
                columna += dc;
                if (!visitadas[fila][columna]) {
                    visitadas[fila][columna] = true;
                    total++;
                }

                while (plano[fila][columna] == '~' && esTransitable(plano, fila + df, columna + dc)) {
                    fila += df;
                    columna += dc;
                    if (!visitadas[fila][columna]) {
                        visitadas[fila][columna] = true;
                        total++;
                    }
                }
            }
        }

        return total;
    }

    // Posición inicial 'S' de Rudolph en el plano
    private static int[] buscarInicio(char[][] plano) {
        for (int f = 0; f < plano.length; f++) {
            for (int c = 0; c < plano[f].length; c++) {
                if (plano[f][c] == 'S') {
                    return new int[] { f, c };
                }
            }
        }
        return new int[] { 0, 0 };
    }

    // Comprueba si una casilla está en el plano y no es una roca
    private static boolean esTransitable(char[][] plano, int fila, int columna) {
        return fila >= 0 && fila < plano.length
                && columna >= 0 && columna < plano[0].length
                && plano[fila][columna] != '#';
    }
}
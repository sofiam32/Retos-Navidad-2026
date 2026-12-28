import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class DIA5 {
    public static void main(String[] args) throws Exception {
        // Leemos el archivo sin duplicados y descartando > a las 22:30
        HashMap<String, String[]> registros = new HashMap<>();
        Scanner sc = new Scanner(new File("dia-5.txt"));

        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (!linea.isEmpty()) {
                String[] partes = linea.split("\\|");
                if (partes[1].compareTo("22:30") <= 0) {
                    registros.putIfAbsent(partes[0], partes);
                }
            }
        }
        sc.close();

        // Guardamos los identificadores anulados
        HashSet<String> anulados = new HashSet<>();
        for (String[] r : registros.values()) {
            if (r[2].equals("ANULA")) {
                anulados.add(r[3]);
            }
        }

        // Nos quedamos solo con los movimientos validos
        ArrayList<String[]> eventos = new ArrayList<>();
        for (String[] r : registros.values()) {
            if (!r[2].equals("ANULA") && !anulados.contains(r[0])) {
                eventos.add(r);
            }
        }

        // Ordenamos por hora y si hay empate por identificador
        eventos.sort((a, b) -> {
            int porHora = a[1].compareTo(b[1]);
            return porHora != 0 ? porHora : a[0].compareTo(b[0]);
        });

        // Aplicamos los movimientos de la biblioteca
        HashSet<String> biblioteca = new HashSet<>();
        for (String[] e : eventos) {
            if (e[4].equals("biblioteca")) {
                if (e[2].equals("ENTRA")) {
                    biblioteca.add(e[3]);
                } else {
                    biblioteca.remove(e[3]);
                }
            }
        }

        // Mostramos a la persona
        for (String persona : biblioteca) {
            System.out.println(persona);
        }
    }
}
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DIA21 {

    private static final String VOCALES = "aeiou";
    private static final List<String> PAREJAS_PROHIBIDAS = List.of("ab", "cd", "pq", "xy");

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-21.txt"
        String ruta = "dia-21.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<String> palabras = leerPalabras(ruta);
        int totalBuenas = contarPalabrasBuenas(palabras);
        System.out.println(totalBuenas);
    }

    // Lee las líneas con contenido
    private static List<String> leerPalabras(String ruta) throws Exception {
        return Files.readAllLines(Path.of(ruta)).stream()
                .map(String::trim)
                .filter(linea -> !linea.isEmpty())
                .toList();
    }

    // Cuenta las palabras que cumplen las tres condiciones
    private static int contarPalabrasBuenas(List<String> palabras) {
        int buenas = 0;
        for (String palabra : palabras) {
            if (esBuena(palabra)) {
                buenas++;
            }
        }
        return buenas;
    }

    private static boolean esBuena(String palabra) {
        return tieneAlMenosTresVocales(palabra)
                && tieneLetraDoble(palabra)
                && !contieneParejaProhibida(palabra);
    }

    private static boolean tieneAlMenosTresVocales(String palabra) {
        int contador = 0;
        for (int i = 0; i < palabra.length(); i++) {
            if (VOCALES.indexOf(palabra.charAt(i)) != -1) {
                contador++;
                if (contador >= 3) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean tieneLetraDoble(String palabra) {
        for (int i = 0; i < palabra.length() - 1; i++) {
            if (palabra.charAt(i) == palabra.charAt(i + 1)) {
                return true;
            }
        }
        return false;
    }

    private static boolean contieneParejaProhibida(String palabra) {
        for (String pareja : PAREJAS_PROHIBIDAS) {
            if (palabra.contains(pareja)) {
                return true;
            }
        }
        return false;
    }
}
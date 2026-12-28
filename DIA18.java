import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DIA18 {

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-18.txt"
        String ruta = "dia-18.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<String> transmisiones = leerTransmisiones(ruta);
        String mensaje = reconstruirMensaje(transmisiones);
        System.out.println(mensaje);
    }

    // Lee las líneas no vacías del fichero
    private static List<String> leerTransmisiones(String ruta) throws Exception {
        return Files.readAllLines(Path.of(ruta)).stream()
                .map(String::trim)
                .filter(linea -> !linea.isEmpty())
                .toList();
    }

    // Construye el mensaje con la letra más frecuente
    private static String reconstruirMensaje(List<String> transmisiones) {
        if (transmisiones.isEmpty()) {
            return "";
        }
        int longitud = transmisiones.get(0).length();
        StringBuilder mensaje = new StringBuilder(longitud);
        for (int columna = 0; columna < longitud; columna++) {
            char caracter = caracterMasFrecuente(transmisiones, columna);
            if (caracter == '_') {
                mensaje.append(' ');
            } else {
                mensaje.append(caracter);
            }
        }
        return mensaje.toString().trim();
    }

    // Calcula la letra con mas apariciones
    private static char caracterMasFrecuente(List<String> transmisiones, int columna) {
        Map<Character, Integer> frecuencias = new HashMap<>();
        for (String linea : transmisiones) {
            char c = linea.charAt(columna);
            frecuencias.put(c, frecuencias.getOrDefault(c, 0) + 1);
        }
        char mejorCaracter = ' ';
        int maxFrecuencia = -1;
        for (Map.Entry<Character, Integer> entrada : frecuencias.entrySet()) {
            if (entrada.getValue() > maxFrecuencia) {
                maxFrecuencia = entrada.getValue();
                mejorCaracter = entrada.getKey();
            }
        }
        return mejorCaracter;
    }
}
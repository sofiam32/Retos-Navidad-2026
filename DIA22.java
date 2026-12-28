import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DIA22 {

    private record Terminacion(String sufijo, long premio) {}

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-22.txt"
        String ruta = "dia-22.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<String> lineas = leerLineas(ruta);
        long premioTotal = calcularPremioTotal(lineas);
        System.out.println(premioTotal);
    }

    // Lee las líneas con contenido
    private static List<String> leerLineas(String ruta) throws Exception {
        return Files.readAllLines(Path.of(ruta)).stream()
                .map(String::trim)
                .filter(linea -> !linea.isEmpty())
                .toList();
    }

    // Indexa todos los sufijos de los N y suma los premios de las Q terminaciones
    private static long calcularPremioTotal(List<String> lineas) {
        String[] cabecera = lineas.get(0).split("\\s+");
        int totalDecimos = Integer.parseInt(cabecera[0]);
        int totalTerminaciones = Integer.parseInt(cabecera[1]);
        List<String> decimos = lineas.subList(1, 1 + totalDecimos);
        Map<String, Integer> frecuenciasSufijos = contarSufijos(decimos);
        long totalEuros = 0L;
        int inicioTerminaciones = 1 + totalDecimos;
        for (int i = 0; i < totalTerminaciones; i++) {
            Terminacion terminacion = parsearTerminacion(lineas.get(inicioTerminaciones + i));
            int coincidencias = frecuenciasSufijos.getOrDefault(terminacion.sufijo(), 0);
            totalEuros += coincidencias * terminacion.premio();
        }
        return totalEuros;
    }

    // Cuenta las veces que aparece cada sufijo en los décimos
    private static Map<String, Integer> contarSufijos(List<String> decimos) {
        Map<String, Integer> frecuencias = new HashMap<>();
        for (String decimo : decimos) {
            for (int inicio = 0; inicio < decimo.length(); inicio++) {
                String sufijo = decimo.substring(inicio);
                frecuencias.put(sufijo, frecuencias.getOrDefault(sufijo, 0) + 1);
            }
        }
        return frecuencias;
    }

    // Convierte una línea de terminacion -> Terminacion
    private static Terminacion parsearTerminacion(String linea) {
        String[] partes = linea.split("\\s+");
        String sufijo = partes[0];
        long premio = Long.parseLong(partes[1]);
        return new Terminacion(sufijo, premio);
    }
}
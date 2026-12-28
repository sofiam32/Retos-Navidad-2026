import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DIA23 {

    private record Conteo(boolean tieneDoble, boolean tieneTriple) {}

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-23.txt"
        String ruta = "dia-23.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<String> codigos = leerCodigos(ruta);
        int resultado = calcularChecksum(codigos);
        System.out.println(resultado);
    }

    // Lee los códigos de caja del fichero
    private static List<String> leerCodigos(String ruta) throws Exception {
        return Files.readAllLines(Path.of(ruta)).stream()
                .map(String::trim)
                .filter(linea -> !linea.isEmpty())
                .toList();
    }

    // Multiplica los códigos tienen letras repetidas 2 veces por los que tienen 3
    private static int calcularChecksum(List<String> codigos) {
        int conDoble = 0;
        int conTriple = 0;
        for (String codigo : codigos) {
            Conteo conteo = analizarCodigo(codigo);
            if (conteo.tieneDoble()) {
                conDoble++;
            }
            if (conteo.tieneTriple()) {
                conTriple++;
            }
        }
        return conDoble * conTriple;
    }

    // Comprueba si un código tiene alguna letra 2 o 3 veces
    private static Conteo analizarCodigo(String codigo) {
        Map<Character, Integer> frecuencias = new HashMap<>();

        for (int i = 0; i < codigo.length(); i++) {
            char c = codigo.charAt(i);
            frecuencias.put(c, frecuencias.getOrDefault(c, 0) + 1);
        }
        boolean tieneDoble = frecuencias.containsValue(2);
        boolean tieneTriple = frecuencias.containsValue(3);
        return new Conteo(tieneDoble, tieneTriple);
    }
}
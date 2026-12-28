import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DIA15 {

    private record Franja(int inicio, int fin) {
        boolean contiene(Franja otra) {
            return this.inicio <= otra.inicio && otra.fin <= this.fin;
        }
    }

    private record Pareja(Franja primera, Franja segunda) {
        boolean tieneFranjaContenida() {
            return primera.contiene(segunda) || segunda.contiene(primera);
        }
    }

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-15.txt"
        String ruta = "dia-15.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<Pareja> parejas = leerParejas(ruta);
        int totalContenidas = contarParejasConContencion(parejas);
        System.out.println(totalContenidas);
    }

    // Lee el fichero y transforma cada línea en una pareja de franjas
    private static List<Pareja> leerParejas(String ruta) throws Exception {
        List<String> lineas = Files.readAllLines(Path.of(ruta));
        List<Pareja> parejas = new ArrayList<>();
        for (String linea : lineas) {
            String limpia = linea.trim();
            if (!limpia.isEmpty()) {
                String[] partes = limpia.split(",");
                Franja primera = parsearFranja(partes[0].trim());
                Franja segunda = parsearFranja(partes[1].trim());
                parejas.add(new Pareja(primera, segunda));
            }
        }
        return parejas;
    }

    // Convierte un texto en una Franja
    private static Franja parsearFranja(String texto) {
        String[] extremos = texto.split("-");
        int inicio = Integer.parseInt(extremos[0].trim());
        int fin = Integer.parseInt(extremos[1].trim());
        return new Franja(inicio, fin);
    }

    // Cuenta las parejas que tienen una franja incluida en la otra
    private static int contarParejasConContencion(List<Pareja> parejas) {
        int contador = 0;
        for (Pareja pareja : parejas) {
            if (pareja.tieneFranjaContenida()) {
                contador++;
            }
        }
        return contador;
    }
}
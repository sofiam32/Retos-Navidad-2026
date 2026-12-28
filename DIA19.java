import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DIA19 {

    private static final int TAMANO_VENTANA = 3;

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-19.txt"
        String ruta = "dia-19.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<Integer> mediciones = leerMediciones(ruta);
        int totalSubidas = contarSubidas(mediciones, TAMANO_VENTANA);
        System.out.println(totalSubidas);
    }

    // Lee los litros de lluvia por hora
    private static List<Integer> leerMediciones(String ruta) throws Exception {
        return Files.readAllLines(Path.of(ruta)).stream()
                .map(String::trim)
                .filter(linea -> !linea.isEmpty())
                .map(Integer::parseInt)
                .toList();
    }

    // Cuenta las veces que la suma de una ventana es mayor que la anterior
    private static int contarSubidas(List<Integer> mediciones, int tamanoVentana) {
        if (mediciones.size() <= tamanoVentana) {
            return 0;
        }
        int subidas = 0;
        int sumaAnterior = sumarVentana(mediciones, 0, tamanoVentana);
        for (int i = 1; i <= mediciones.size() - tamanoVentana; i++) {
            int sumaActual = sumarVentana(mediciones, i, tamanoVentana);
            if (sumaActual > sumaAnterior) {
                subidas++;
            }
            sumaAnterior = sumaActual;
        }
        return subidas;
    }

    // Suma los elementos de una ventana que empieza en inicio
    private static int sumarVentana(List<Integer> mediciones, int inicio, int tamanoVentana) {
        int suma = 0;
        for (int i = inicio; i < inicio + tamanoVentana; i++) {
            suma += mediciones.get(i);
        }
        return suma;
    }
}
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class DIA12 {

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-12.txt"
        String ruta = "dia-12.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<String> maletas = leerMaletas(ruta);
        int sumaTotal = calcularSumaPrioridades(maletas);
        System.out.println(sumaTotal);
    }

    // Lee las líneas con contenido
    private static List<String> leerMaletas(String ruta) throws Exception {
        List<String> maletas = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(ruta))) {
            while (sc.hasNextLine()) {
                String linea = sc.nextLine().trim();
                if (!linea.isEmpty()) {
                    maletas.add(linea);
                }
            }
        }

        return maletas;
    }

    // Suma el valor del objeto repetido de cada maleta
    private static int calcularSumaPrioridades(List<String> maletas) {
        int total = 0;
        for (String maleta : maletas) {
            char repetido = encontrarObjetoRepetido(maleta);
            total += calcularValorObjeto(repetido);
        }
        return total;
    }

    // Encuentra la letra que aparece tanto en la primera como en la segunda mitad
    private static char encontrarObjetoRepetido(String maleta) {
        int mitad = maleta.length() / 2;
        Set<Character> primerCompartimento = new HashSet<>();
        for (int i = 0; i < mitad; i++) {
            primerCompartimento.add(maleta.charAt(i));
        }
        char encontrado = 0;
        for (int i = mitad; i < maleta.length() && encontrado == 0; i++) {
            char objeto = maleta.charAt(i);
            if (primerCompartimento.contains(objeto)) {
                encontrado = objeto;
            }
        }
        return encontrado;
    }

    // Convierte letras en valores
    private static int calcularValorObjeto(char objeto) {
        if (objeto >= 'a' && objeto <= 'z') {
            return objeto - 'a' + 1;
        }
        return objeto - 'A' + 27;
    }
}
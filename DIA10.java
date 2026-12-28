import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DIA10 {

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-10.txt"
        String ruta = "dia-10.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<String> etiquetas = leerEtiquetas(ruta);
        int totalEuros = calcularTotal(etiquetas);
        System.out.println(totalEuros);
    }

    // Lee las líneas no vacías del fichero
    private static List<String> leerEtiquetas(String ruta) throws Exception {
        List<String> etiquetas = new ArrayList<>();

        try (Scanner sc = new Scanner(new File(ruta))) {
            while (sc.hasNextLine()) {
                String linea = sc.nextLine().trim();
                if (!linea.isEmpty()) {
                    etiquetas.add(linea);
                }
            }
        }
        return etiquetas;
    }

    // Suma el precio de cada etiqueta
    private static int calcularTotal(List<String> etiquetas) {
        int suma = 0;
        for (String etiqueta : etiquetas) {
            suma += obtenerPrecio(etiqueta);
        }
        return suma;
    }

    // Forma el número de dos cifras
    private static int obtenerPrecio(String etiqueta) {
        int primeraCifra = -1;
        int ultimaCifra = -1;
        for (int i = 0; i < etiqueta.length(); i++) {
            char c = etiqueta.charAt(i);
            if (Character.isDigit(c)) {
                int valor = Character.getNumericValue(c);
                if (primeraCifra == -1) {
                    primeraCifra = valor;
                }
                ultimaCifra = valor;
            }
        }
        if (primeraCifra == -1) {
            return 0;
        }
        return primeraCifra * 10 + ultimaCifra;
    }
}
import java.io.File;
import java.util.HashSet;
import java.util.Scanner;

public class DIA6 {
    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica, usa "dia-6.txt"
        String ruta;
        if (args.length > 0) {
            ruta = args[0];
        } else {
            ruta = "dia-6.txt";
        }

        int objetivo = 2026;

        // Guardamos los precios ya leídos para buscar su complemento en una sola pasada
        HashSet<Integer> vistos = new HashSet<>();
        int resultado = 0;
        boolean encontrado = false;

        try (Scanner sc = new Scanner(new File(ruta))) {
            // Leemos los precios hasta encontrar la pareja que sume el objetivo
            while (sc.hasNextLine() && !encontrado) {
                String linea = sc.nextLine().trim();
                if (!linea.isEmpty()) {
                    int precio = Integer.parseInt(linea);
                    int complemento = objetivo - precio;

                    // Si ya hemos visto el precio complementario, calculamos el producto
                    if (vistos.contains(complemento)) {
                        resultado = precio * complemento;
                        encontrado = true;
                    } else {
                        vistos.add(precio);
                    }
                }
            }
        }
        // Mostramos el resultado de la multiplicación
        System.out.println(resultado);
    }
}
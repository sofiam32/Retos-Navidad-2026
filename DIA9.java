import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DIA9 {

    // Dimensiones de la caja
    private record Caja(int largo, int ancho, int alto) {}

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica y usa "dia-9.txt"
        String ruta = "dia-9.txt";
        if (args.length > 0) {
            ruta = args[0];
        }

        List<Caja> cajas = leerCajas(ruta);
        int totalPapel = calcularPapelTotal(cajas);
        System.out.println(totalPapel);
    }

    // Lee el fichero y convierte la línea en Caja
    private static List<Caja> leerCajas(String ruta) throws Exception {
        List<Caja> cajas = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(ruta))) {
            while (sc.hasNextLine()) {
                String linea = sc.nextLine().trim();
                if (!linea.isEmpty()) {
                    String[] partes = linea.split("x");
                    int largo = Integer.parseInt(partes[0]);
                    int ancho = Integer.parseInt(partes[1]);
                    int alto = Integer.parseInt(partes[2]);
                    cajas.add(new Caja(largo, ancho, alto));
                }
            }
        }
        return cajas;
    }
    // Suma todo el papel para envolver todas las cajas
    private static int calcularPapelTotal(List<Caja> cajas) {
        int total = 0;
        for (Caja caja : cajas) {
            total += calcularPapelCaja(caja);
        }
        return total;
    }

    // Area de las caras + extra -> cara pequeña
    private static int calcularPapelCaja(Caja caja) {
        int cara1 = caja.largo() * caja.ancho();
        int cara2 = caja.ancho() * caja.alto();
        int cara3 = caja.largo() * caja.alto();
        int caraMenor = Math.min(cara1, Math.min(cara2, cara3));
        return 2 * (cara1 + cara2 + cara3) + caraMenor;
    }
}
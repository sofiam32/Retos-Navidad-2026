import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class DIA8 {

    private record Item(String producto, int cantidad) {}

    private record Datos(
            Map<String, Integer> precios,
            Map<String, Integer> stock,
            Map<String, String> sustitutos,
            Map<String, List<Item>> cestas,
            List<String> encargos
    ) {}

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica, usa dia-8.txt
        String ruta = "dia-8.txt";
        if (args.length > 0) {
            ruta = args[0];
        }

        Datos datos = leerDatos(ruta);
        int facturacion = calcularFacturacion(datos);

        System.out.println(facturacion);
    }

    // Lee los cuatro bloques del fichero
    private static Datos leerDatos(String ruta) throws Exception {
        Map<String, Integer> precios = new HashMap<>();
        Map<String, Integer> stock = new HashMap<>();
        Map<String, String> sustitutos = new HashMap<>();
        Map<String, List<Item>> cestas = new HashMap<>();
        List<String> encargos = new ArrayList<>();

        String bloque = "";

        try (Scanner sc = new Scanner(new File(ruta))) {
            while (sc.hasNextLine()) {
                String linea = sc.nextLine().trim();
                if (linea.isEmpty()) {
                    continue;
                }

                if (linea.equals("DESPENSA") || linea.equals("SUSTITUTOS") || linea.equals("CESTAS") || linea.equals("ENCARGOS")) {
                    bloque = linea;
                } else if (bloque.equals("DESPENSA")) {
                    String[] partes = linea.split("\\|");
                    String producto = partes[0].trim();
                    int precio = Integer.parseInt(partes[1].trim().split(" ")[0]);
                    int unidades = Integer.parseInt(partes[2].trim().split(" ")[1]);
                    precios.put(producto, precio);
                    stock.put(producto, unidades);
                } else if (bloque.equals("SUSTITUTOS")) {
                    String[] partes = linea.split("->|→");
                    sustitutos.put(partes[0].trim(), partes[1].trim());
                } else if (bloque.equals("CESTAS")) {
                    String[] partes = linea.split(":", 2);
                    String nombreCesta = partes[0].trim();
                    cestas.put(nombreCesta, parsearItems(partes[1].trim()));
                } else if (bloque.equals("ENCARGOS")) {
                    String[] partes = linea.split("\\|");
                    encargos.add(partes[2].trim());
                }
            }
        }

        return new Datos(precios, stock, sustitutos, cestas, encargos);
    }

    // Lista de productos de una cesta -> Item
    private static List<Item> parsearItems(String textoItems) {
        List<Item> items = new ArrayList<>();
        String[] elementos = textoItems.split(",");

        for (String elemento : elementos) {
            String limpio = elemento.trim();
            int posX = limpio.lastIndexOf(" x");
            if (posX != -1 && limpio.substring(posX + 2).matches("\\d+")) {
                String producto = limpio.substring(0, posX).trim();
                int cantidad = Integer.parseInt(limpio.substring(posX + 2));
                items.add(new Item(producto, cantidad));
            } else {
                items.add(new Item(limpio, 1));
            }
        }

        return items;
    }

    // Encargos en orden y suma el precio de las cestas que sí se pueden montar
    private static int calcularFacturacion(Datos datos) {
        Map<String, Integer> stockActual = new HashMap<>(datos.stock());
        int totalEuros = 0;

        for (String nombreCesta : datos.encargos()) {
            List<Item> receta = datos.cestas().get(nombreCesta);
            Map<String, Integer> stockTemporal = new HashMap<>(stockActual);
            int costeCesta = intentarMontarCesta(receta, stockTemporal, datos.precios(), datos.sustitutos());

            // Si la cesta se puede montar -> actualizamos el stock y sumamos el coste
            if (costeCesta >= 0) {
                stockActual = stockTemporal;
                totalEuros += costeCesta;
            }
        }

        return totalEuros;
    }

    // Intenta montar una cesta sobre un stock temporal -> devuelve su coste o -1 si falta algún producto
    private static int intentarMontarCesta(
            List<Item> receta,
            Map<String, Integer> stockTemporal,
            Map<String, Integer> precios,
            Map<String, String> sustitutos
    ) {
        int coste = 0;

        for (Item item : receta) {
            String prod = item.producto();
            int necesarios = item.cantidad();
            int disponibles = stockTemporal.getOrDefault(prod, 0);

            int usadosOriginal = Math.min(disponibles, necesarios);
            stockTemporal.put(prod, disponibles - usadosOriginal);
            coste += usadosOriginal * precios.get(prod);

            int faltan = necesarios - usadosOriginal;
            if (faltan > 0) {
                String sustituto = sustitutos.get(prod);
                int dispSustituto = sustituto != null ? stockTemporal.getOrDefault(sustituto, 0) : 0;

                if (dispSustituto < faltan) {
                    return -1;
                }
                stockTemporal.put(sustituto, dispSustituto - faltan);
                coste += faltan * precios.get(sustituto);
            }
        }
        return coste;
    }
}
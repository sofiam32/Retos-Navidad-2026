import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class DIA1 {

    public static void main(String[] args) {
        String ruta = "dia-1.txt";

        // Listas para guardar los datos
        List<String> nombres = new ArrayList<>();
        List<Integer> bondades = new ArrayList<>();
        List<Integer> precios = new ArrayList<>();

        // Leemos el archivo
        try {
            BufferedReader lector = new BufferedReader(new FileReader(ruta));
            String linea = lector.readLine();

            while (linea != null) {
                String[] partes = linea.split(";");

                String nombre = partes[0];
                int bondad = Integer.parseInt(partes[1]);
                int precio = Integer.parseInt(partes[2]);

                // Solo guardamos si la bondad es 5 o más
                if (bondad >= 5) {
                    nombres.add(nombre);
                    bondades.add(bondad);
                    precios.add(precio);
                }

                linea = lector.readLine();
            }
            lector.close();
        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return;
        }

        // Ordenamos usando el método de la burbuja
        // Recorremos la lista y si encontramos a alguien con más bondad, los intercambiamos.
        for (int i = 0; i < nombres.size(); i++) {
            for (int j = 0; j < nombres.size() - 1; j++) {

                // Si el de la izquierda tiene menos bondad que el de la derecha, se intercambian
                if (bondades.get(j) < bondades.get(j + 1)) {
                    // Intercambiamos el nombre
                    String nombreTemp = nombres.get(j);
                    nombres.set(j, nombres.get(j + 1));
                    nombres.set(j + 1, nombreTemp);

                    // Intercambiamos la bondad
                    int bondadTemp = bondades.get(j);
                    bondades.set(j, bondades.get(j + 1));
                    bondades.set(j + 1, bondadTemp);

                    // Intercambiamos el precio
                    int precioTemp = precios.get(j);
                    precios.set(j, precios.get(j + 1));
                    precios.set(j + 1, precioTemp);
                }
                // Si tienen la misma bondad no hacemos nada, así se quedan en el orden original
            }
        }

        // Repartimos los regalos
        int monedas = 600;
        int regalosEntregados = 0;

        for (int i = 0; i < nombres.size(); i++) {
            int precioRegalo = precios.get(i);

            if (precioRegalo <= monedas) {
                monedas = monedas - precioRegalo;
                regalosEntregados++;
            }
        }

        // Mostramos el resultado
        System.out.println(regalosEntregados);
    }
}
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DIA17 {

    private record Politica(int minimo, int maximo, char letra) {
        boolean esValida(String contrasena) {
            int apariciones = 0;
            for (int i = 0; i < contrasena.length(); i++) {
                if (contrasena.charAt(i) == letra) {
                    apariciones++;
                }
            }
            return apariciones >= minimo && apariciones <= maximo;
        }
    }

    private record RegistroContrasena(Politica politica, String contrasena) {
        boolean cumpleNorma() {
            return politica.esValida(contrasena);
        }
    }

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-17.txt"
        String ruta = "dia-17.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<RegistroContrasena> registros = leerRegistros(ruta);
        int totalValidas = contarContrasenasValidas(registros);
        System.out.println(totalValidas);
    }

    // Lee el fichero y convierte la línea en RegistroContrasena
    private static List<RegistroContrasena> leerRegistros(String ruta) throws Exception {
        List<String> lineas = Files.readAllLines(Path.of(ruta));
        List<RegistroContrasena> registros = new ArrayList<>();
        for (String linea : lineas) {
            String limpia = linea.trim();
            if (!limpia.isEmpty()) {
                registros.add(parsearRegistro(limpia));
            }
        }
        return registros;
    }

    // Extrae la política y la contraseña
    private static RegistroContrasena parsearRegistro(String linea) {
        String[] partes = linea.split(":");
        String[] regla = partes[0].trim().split("\\s+");
        String[] limites = regla[0].split("-");
        int minimo = Integer.parseInt(limites[0]);
        int maximo = Integer.parseInt(limites[1]);
        char letra = regla[1].charAt(0);
        String contrasena = partes[1].trim();
        return new RegistroContrasena(new Politica(minimo, maximo, letra), contrasena);
    }

    // Cuenta las contraseñas que cumplen la política
    private static int contarContrasenasValidas(List<RegistroContrasena> registros) {
        int validas = 0;
        for (RegistroContrasena registro : registros) {
            if (registro.cumpleNorma()) {
                validas++;
            }
        }
        return validas;
    }
}
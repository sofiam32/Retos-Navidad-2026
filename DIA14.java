import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DIA14 {

    private enum Direccion {
        NORTE(0, 1),
        ESTE(1, 0),
        SUR(0, -1),
        OESTE(-1, 0);

        private final int dx;
        private final int dy;

        Direccion(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }
        Direccion girar(char giro) {
            Direccion[] valores = values();
            int paso = (giro == 'D') ? 1 : 3;
            return valores[(ordinal() + paso) % valores.length];
        }
        int dx() {
            return dx;
        }
        int dy() {
            return dy;
        }
    }

    private record Indicacion(char giro, int manzanas) {}

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-14.txt"
        String ruta = "dia-14.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<Indicacion> indicaciones = leerIndicaciones(ruta);
        int distanciaTotal = calcularDistanciaManhattan(indicaciones);
        System.out.println(distanciaTotal);
    }

    // Lee el fichero y convierte cada línea en una Indicacion
    private static List<Indicacion> leerIndicaciones(String ruta) throws Exception {
        String contenido = Files.readString(Path.of(ruta)).trim();
        List<Indicacion> indicaciones = new ArrayList<>();
        for (String token : contenido.split(",")) {
            String limpio = token.trim();
            if (!limpio.isEmpty()) {
                char giro = limpio.charAt(0);
                int manzanas = Integer.parseInt(limpio.substring(1));
                indicaciones.add(new Indicacion(giro, manzanas));
            }
        }
        return indicaciones;
    }

    // Recorrido desde el origen -> devuelve |x| + |y|
    private static int calcularDistanciaManhattan(List<Indicacion> indicaciones) {
        Direccion actual = Direccion.NORTE;
        int x = 0;
        int y = 0;
        for (Indicacion indicacion : indicaciones) {
            actual = actual.girar(indicacion.giro());
            x += actual.dx() * indicacion.manzanas();
            y += actual.dy() * indicacion.manzanas();
        }
        return Math.abs(x) + Math.abs(y);
    }
}
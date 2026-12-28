import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DIA20 {

    private enum Jugada {
        PIEDRA(1),
        PAPEL(2),
        TIJERA(3);

        private final int puntosForma;

        Jugada(int puntosForma) {
            this.puntosForma = puntosForma;
        }

        int puntosForma() {
            return puntosForma;
        }

        boolean ganaA(Jugada otra) {
            return (this == PIEDRA && otra == TIJERA)
                    || (this == TIJERA && otra == PAPEL)
                    || (this == PAPEL && otra == PIEDRA);
        }

        static Jugada desdeCodigo(String codigo) {
            return switch (codigo) {
                case "A", "X" -> PIEDRA;
                case "B", "Y" -> PAPEL;
                case "C", "Z" -> TIJERA;
                default -> throw new IllegalArgumentException("Código inválido: " + codigo);
            };
        }
    }

    private record Ronda(Jugada oponente, Jugada mia) {
        int calcularPuntos() {
            int puntosResultado;
            if (mia == oponente) {
                puntosResultado = 3;
            } else if (mia.ganaA(oponente)) {
                puntosResultado = 6;
            } else {
                puntosResultado = 0;
            }
            return mia.puntosForma() + puntosResultado;
        }
    }

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-20.txt"
        String ruta = "dia-20.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<Ronda> rondas = leerRondas(ruta);
        int puntuacionTotal = calcularPuntuacionTotal(rondas);
        System.out.println(puntuacionTotal);
    }

    // Lee las líneas con contenido -> Ronda
    private static List<Ronda> leerRondas(String ruta) throws Exception {
        List<String> lineas = Files.readAllLines(Path.of(ruta));
        List<Ronda> rondas = new ArrayList<>();
        for (String linea : lineas) {
            String limpia = linea.trim();
            if (!limpia.isEmpty()) {
                String[] partes = limpia.split("\\s+");
                Jugada oponente = Jugada.desdeCodigo(partes[0]);
                Jugada mia = Jugada.desdeCodigo(partes[1]);
                rondas.add(new Ronda(oponente, mia));
            }
        }
        return rondas;
    }

    // Recoge la puntuación de todas las rondas
    private static int calcularPuntuacionTotal(List<Ronda> rondas) {
        int total = 0;
        for (Ronda ronda : rondas) {
            total += ronda.calcularPuntos();
        }
        return total;
    }
}
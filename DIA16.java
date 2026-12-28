import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DIA16 {

    private record Guirnalda(int consumo, int metros) {}

    private record Configuracion(int potenciaMaxima, List<Guirnalda> guirnaldas) {}

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-16.txt"
        String ruta = "dia-16.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        Configuracion config = leerConfiguracion(ruta);
        int maxMetros = buscarMejorCombinacion(config.guirnaldas(), 0, config.potenciaMaxima());
        System.out.println(maxMetros);
    }

    // Lee la potencia disponible P y la lista de N guirnaldas
    private static Configuracion leerConfiguracion(String ruta) throws Exception {
        List<String> lineas = Files.readAllLines(Path.of(ruta)).stream()
                .map(String::trim)
                .filter(linea -> !linea.isEmpty())
                .toList();
        String[] cabecera = lineas.get(0).split("\\s+");
        int totalGuirnaldas = Integer.parseInt(cabecera[0]);
        int potenciaMaxima = Integer.parseInt(cabecera[1]);
        List<Guirnalda> guirnaldas = new ArrayList<>();
        for (int i = 1; i <= totalGuirnaldas && i < lineas.size(); i++) {
            String[] partes = lineas.get(i).split("\\s+");
            int consumo = Integer.parseInt(partes[0]);
            int metros = Integer.parseInt(partes[1]);
            guirnaldas.add(new Guirnalda(consumo, metros));
        }
        return new Configuracion(potenciaMaxima, guirnaldas);
    }

    // Explora recursivamente las dos opciones para cada guirnalda
    private static int buscarMejorCombinacion(List<Guirnalda> guirnaldas, int indice, int potenciaRestante) {
        if (indice == guirnaldas.size() || potenciaRestante == 0) {
            return 0;
        }
        Guirnalda actual = guirnaldas.get(indice);
        // No encender esta guirnalda
        int mejorSinEncender = buscarMejorCombinacion(guirnaldas, indice + 1, potenciaRestante);
        // Encenderla si cabe
        if (actual.consumo() > potenciaRestante) {
            return mejorSinEncender;
        }
        int mejorEncendiendo = actual.metros()
                + buscarMejorCombinacion(guirnaldas, indice + 1, potenciaRestante - actual.consumo());
        return Math.max(mejorSinEncender, mejorEncendiendo);
    }
}
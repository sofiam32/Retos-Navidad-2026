import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DIA24 {

    private record Proyecto(int capacidadPorDia, int totalDias, List<int[]> peticiones) {}

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-24.txt"
        String ruta = "dia-24.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<Proyecto> proyectos = leerProyectos(ruta);
        int proyectosViables = contarProyectosViables(proyectos);
        System.out.println(proyectosViables);
    }

    // Lee los proyectos y hace el dia festivo -> entero
    private static List<Proyecto> leerProyectos(String ruta) throws Exception {
        List<String> lineas = Files.readAllLines(Path.of(ruta)).stream()
                .map(String::trim)
                .filter(linea -> !linea.isEmpty())
                .toList();
        int indice = 0;
        int totalProyectos = Integer.parseInt(lineas.get(indice++));
        List<Proyecto> proyectos = new ArrayList<>(totalProyectos);
        for (int p = 0; p < totalProyectos; p++) {
            String[] cabecera = lineas.get(indice++).split("\\s+");
            int totalPersonas = Integer.parseInt(cabecera[0]);
            int totalDias = Integer.parseInt(cabecera[1]);
            int capacidad = Integer.parseInt(cabecera[2]);
            String[] nombresDias = lineas.get(indice++).split("\\s+");
            Map<String, Integer> indiceDia = new HashMap<>();
            for (int d = 0; d < totalDias; d++) {
                indiceDia.put(nombresDias[d], d);
            }
            List<int[]> peticiones = new ArrayList<>(totalPersonas);
            for (int i = 0; i < totalPersonas; i++) {
                String[] eleccion = lineas.get(indice++).split("\\s+");
                int dia1 = indiceDia.get(eleccion[0]);
                int dia2 = indiceDia.get(eleccion[1]);
                peticiones.add(new int[]{dia1, dia2});
            }
            proyectos.add(new Proyecto(capacidad, totalDias, peticiones));
        }
        return proyectos;
    }

    // Cuenta los proyectos que se pueden asignar a todos
    private static int contarProyectosViables(List<Proyecto> proyectos) {
        int viables = 0;
        for (Proyecto proyecto : proyectos) {
            if (sePuedeAsignar(proyecto)) {
                viables++;
            }
        }
        return viables;
    }

    // Asignar un día por persona recolocando asignaciones
    private static boolean sePuedeAsignar(Proyecto proyecto) {
        List<List<Integer>> asignadosPorDia = new ArrayList<>(proyecto.totalDias());
        for (int d = 0; d < proyecto.totalDias(); d++) {
            asignadosPorDia.add(new ArrayList<>());
        }
        for (int persona = 0; persona < proyecto.peticiones().size(); persona++) {
            boolean[] visitado = new boolean[proyecto.totalDias()];
            if (!intentarColocar(persona, proyecto, asignadosPorDia, visitado)) {
                return false;
            }
        }
        return true;
    }

    // Busca un hueco libre directo o recoloca a alguien
    private static boolean intentarColocar(
            int persona,
            Proyecto proyecto,
            List<List<Integer>> asignadosPorDia,
            boolean[] visitado) {
        for (int dia : proyecto.peticiones().get(persona)) {
            if (visitado[dia]) {
                continue;
            }
            visitado[dia] = true;
            List<Integer> enEsteDia = asignadosPorDia.get(dia);
            if (enEsteDia.size() < proyecto.capacidadPorDia()) {
                enEsteDia.add(persona);
                return true;
            }
            for (int pos = 0; pos < enEsteDia.size(); pos++) {
                int ocupante = enEsteDia.get(pos);
                if (intentarColocar(ocupante, proyecto, asignadosPorDia, visitado)) {
                    enEsteDia.set(pos, persona);
                    return true;
                }
            }
        }
        return false;
    }
}
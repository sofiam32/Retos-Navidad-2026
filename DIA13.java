import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class DIA13 {

    private record Evento(int tipo, long valor) {}

    private record Configuracion(int capacidadMaxima, List<Evento> eventos) {}

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento, si no se indica -> usa "dia-13.txt"
        String ruta = "dia-13.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        Configuracion config = leerEventos(ruta);
        long brilloTotal = calcularBrilloFinal(config);
        System.out.println(brilloTotal);
    }

    // Lee la capacidad K y la lista de N eventos del fichero
    private static Configuracion leerEventos(String ruta) throws Exception {
        List<Evento> eventos = new ArrayList<>();
        int capacidad = 0;
        try (Scanner sc = new Scanner(new File(ruta))) {
            int totalEventos = sc.nextInt();
            capacidad = sc.nextInt();
            for (int i = 0; i < totalEventos && sc.hasNextInt(); i++) {
                int tipo = sc.nextInt();
                long valor = sc.nextLong();
                eventos.add(new Evento(tipo, valor));
            }
        }
        return new Configuracion(capacidad, eventos);
    }

    // Simula los eventos usando un min-heap para acceder al adorno más apagado
    private static long calcularBrilloFinal(Configuracion config) {
        PriorityQueue<Long> arbol = new PriorityQueue<>();
        int capacidad = config.capacidadMaxima();
        for (Evento evento : config.eventos()) {
            if (evento.tipo() == 1) {
                colgarAdorno(arbol, capacidad, evento.valor());
            } else if (evento.tipo() == 2) {
                cambiarPilas(arbol, evento.valor());
            }
        }
        long suma = 0;
        for (long brillo : arbol) {
            suma += brillo;
        }
        return suma;
    }

    // Cuelga el adorno si hay hueco o si brilla más que el mínimo
    private static void colgarAdorno(PriorityQueue<Long> arbol, int capacidad, long brilloNuevo) {
        if (capacidad <= 0) {
            return;
        }
        if (arbol.size() < capacidad) {
            arbol.offer(brilloNuevo);
        } else if (brilloNuevo > arbol.peek()) {
            arbol.poll();
            arbol.offer(brilloNuevo);
        }
    }

    // Aumenta el brillo del adorno más apagado del árbol en X unidades
    private static void cambiarPilas(PriorityQueue<Long> arbol, long incremento) {
        if (!arbol.isEmpty()) {
            long masApagado = arbol.poll();
            arbol.offer(masApagado + incremento);
        }
    }
}
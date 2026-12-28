import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class DIA11 {

    // Documento compartido
    private static class Documento {
        private final Set<String> personas;

        Documento() {
            this.personas = new HashSet<>();
        }

        Documento(Documento origen) {
            this.personas = new HashSet<>(origen.personas);
        }

        void anadir(String persona) {
            personas.add(persona);
        }

        void quitar(String persona) {
            personas.remove(persona);
        }

        int total() {
            return personas.size();
        }
    }

    // Referencias activas y historial de operaciones ejecutadas
    private static class Contexto {
        private final Map<String, Documento> referencias = new HashMap<>();
        private final Map<Integer, Operacion> historial = new HashMap<>();

        Documento obtener(String nombre) {
            return referencias.get(nombre);
        }

        void asignar(String nombre, Documento doc) {
            referencias.put(nombre, doc);
        }

        void registrar(int linea, Operacion op) {
            historial.put(linea, op);
        }

        Operacion buscarOperacion(int linea) {
            return historial.get(linea);
        }
    }

    // Contrato para cualquier operación
    private interface Operacion {
        void ejecutar(Contexto ctx);
        default void alternarDeshacer(Contexto ctx) {}
    }

    private record OperacionNueva(String nombre) implements Operacion {
        @Override
        public void ejecutar(Contexto ctx) {
            ctx.asignar(nombre, new Documento());
        }
    }

    private record OperacionCopia(String destino, String origen) implements Operacion {
        @Override
        public void ejecutar(Contexto ctx) {
            ctx.asignar(destino, new Documento(ctx.obtener(origen)));
        }
    }

    private record OperacionAlias(String destino, String origen) implements Operacion {
        @Override
        public void ejecutar(Contexto ctx) {
            ctx.asignar(destino, ctx.obtener(origen));
        }
    }

    private static class OperacionAnadir implements Operacion {
        private final String lista;
        private final String persona;
        private Documento docAfectado;
        private boolean activa;

        OperacionAnadir(String lista, String persona) {
            this.lista = lista;
            this.persona = persona;
        }

        @Override
        public void ejecutar(Contexto ctx) {
            docAfectado = ctx.obtener(lista);
            docAfectado.anadir(persona);
            activa = true;
        }

        @Override
        public void alternarDeshacer(Contexto ctx) {
            if (activa) {
                docAfectado.quitar(persona);
            } else {
                docAfectado.anadir(persona);
            }
            activa = !activa;
        }
    }

    private static class OperacionQuitar implements Operacion {
        private final String lista;
        private final String persona;
        private Documento docAfectado;
        private boolean activa;

        OperacionQuitar(String lista, String persona) {
            this.lista = lista;
            this.persona = persona;
        }

        @Override
        public void ejecutar(Contexto ctx) {
            docAfectado = ctx.obtener(lista);
            docAfectado.quitar(persona);
            activa = true;
        }

        @Override
        public void alternarDeshacer(Contexto ctx) {
            if (activa) {
                docAfectado.anadir(persona);
            } else {
                docAfectado.quitar(persona);
            }
            activa = !activa;
        }
    }

    private record OperacionDeshacer(int lineaObjetivo) implements Operacion {
        @Override
        public void ejecutar(Contexto ctx) {
            ctx.buscarOperacion(lineaObjetivo).alternarDeshacer(ctx);
        }

        @Override
        public void alternarDeshacer(Contexto ctx) {
            ctx.buscarOperacion(lineaObjetivo).alternarDeshacer(ctx);
        }
    }

    private record EntradaHistorial(int numero, Operacion operacion) {}

    public static void main(String[] args) throws Exception {
        // Recibe la ruta del archivo por argumento; si no se indica, usa "dia-11.txt"
        String ruta = "dia-11.txt";
        if (args.length > 0) {
            ruta = args[0];
        }
        List<EntradaHistorial> entradas = leerHistorial(ruta);
        int totalTraviesos = procesarHistorial(entradas);
        System.out.println(totalTraviesos);
    }

    // Lee el fichero y parsea cada línea en su operación
    private static List<EntradaHistorial> leerHistorial(String ruta) throws Exception {
        List<EntradaHistorial> entradas = new ArrayList<>();

        try (Scanner sc = new Scanner(new File(ruta))) {
            while (sc.hasNextLine()) {
                String linea = sc.nextLine().trim();
                if (!linea.isEmpty()) {
                    String[] partes = linea.split("\\|");
                    int numero = Integer.parseInt(partes[0].trim());
                    Operacion op = parsearOperacion(partes[2].trim());
                    entradas.add(new EntradaHistorial(numero, op));
                }
            }
        }
        return entradas;
    }

    // Instrucción -> Operacion
    private static Operacion parsearOperacion(String texto) {
        if (texto.startsWith("nueva ")) {
            return new OperacionNueva(texto.substring(6).trim());
        }
        if (texto.contains(" = copia de ")) {
            String[] partes = texto.split(" = copia de ");
            return new OperacionCopia(partes[0].trim(), partes[1].trim());
        }
        if (texto.contains(" = ")) {
            String[] partes = texto.split(" = ");
            return new OperacionAlias(partes[0].trim(), partes[1].trim());
        }
        if (texto.contains(" + ")) {
            String[] partes = texto.split(" \\+ ");
            return new OperacionAnadir(partes[0].trim(), partes[1].trim());
        }
        if (texto.contains(" - ")) {
            String[] partes = texto.split(" - ");
            return new OperacionQuitar(partes[0].trim(), partes[1].trim());
        }
        if (texto.startsWith("deshacer ")) {
            int linea = Integer.parseInt(texto.substring(9).trim());
            return new OperacionDeshacer(linea);
        }
        throw new IllegalArgumentException("Operación desconocida: " + texto);
    }

    // Ejecuta todas las operaciones en orden y devuelve el tamaño final
    private static int procesarHistorial(List<EntradaHistorial> entradas) {
        Contexto ctx = new Contexto();
        for (EntradaHistorial entrada : entradas) {
            entrada.operacion().ejecutar(ctx);
            ctx.registrar(entrada.numero(), entrada.operacion());
        }
        return ctx.obtener("traviesos").total();
    }
}
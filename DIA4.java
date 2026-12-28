import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class DIA4 {
    public static void main(String[] args) throws Exception {
        // Abrimos el archivo de entrada
        Scanner sc = new Scanner(new File("dia-4.txt"));

        // Lista para guardar el total que lleva cada persona
        ArrayList<Integer> totales = new ArrayList<>();
        int sumaPersona = 0;

        // Recorremos el archivo agrupando por persona
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();

            if (linea.isEmpty()) {
                // Línea en blanco -> termina una persona y el contador se reinicia
                totales.add(sumaPersona);
                sumaPersona = 0;
            } else {
                // Sumamos el peso de la bandeja actual al total de la persona
                sumaPersona = sumaPersona + Integer.parseInt(linea);
            }
        }
        sc.close();

        // Guardamos el último bloque de datos si no terminó con una línea en blanco
        totales.add(sumaPersona);

        // Ordenamos los totales de mayor a menor
        Collections.sort(totales, Collections.reverseOrder());

        // Sumamos las tres personas que más gramos llevaron
        int resultado = totales.get(0) + totales.get(1) + totales.get(2);

        // Mostramos el resultado
        System.out.println(resultado);
    }
}
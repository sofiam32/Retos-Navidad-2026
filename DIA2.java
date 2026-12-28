import java.io.BufferedReader;
import java.io.FileReader;

public class DIA2 {

    public static void main(String[] args) {
        String ruta = "dia-2.txt";

        try {
            BufferedReader lector = new BufferedReader(new FileReader(ruta));
            String lineaCifrada = lector.readLine();
            lector.close();

            if (lineaCifrada == null) {
                System.out.println("El archivo está vacío.");
                return;
            }

            // Resultado
            StringBuilder mensajeDescifrado = new StringBuilder();

            // Recorremos todo el texto, aplicando ROT13 a cada letra
            for (int i = 0; i < lineaCifrada.length(); i++) {
                char letra = lineaCifrada.charAt(i);

                // Minúscula
                if (letra >= 'a' && letra <= 'z') {
                    // Sumamos 13. Si nos pasamos de z, volvemos a la a
                    letra = (char) (letra + 13);
                    if (letra > 'z') {
                        letra = (char) (letra - 26);
                    }
                }
                // Mayúscula
                else if (letra >= 'A' && letra <= 'Z') {
                    letra = (char) (letra + 13);
                    if (letra > 'Z') {
                        letra = (char) (letra - 26);
                    }
                }
                mensajeDescifrado.append(letra);
            }

            // Convertimos el StringBuilder a String para mostrarlo
            String textoCompleto = mensajeDescifrado.toString();

            // Muestra el mensaje descifrado
            System.out.println("Mensaje descifrado: " + textoCompleto);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
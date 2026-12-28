import java.io.File;
import java.util.Scanner;

public class DIA3 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("dia-3.txt"));
        String secuencia = sc.nextLine().trim();
        sc.close();

        int planta = 0;
        int i = 0;

        while (i < secuencia.length() && planta != -1) {
            if (secuencia.charAt(i) == '^') {
                planta++;
            } else {
                planta--;
            }
            i++;
        }

        if (planta == -1) {
            System.out.println(i);
        }
    }
}
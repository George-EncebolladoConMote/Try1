/**
 * @author  GEORGE
 */
import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            for (int numero = 1; numero <= 50; numero++) {
                System.out.println(numero);
            }
        }
    }
}

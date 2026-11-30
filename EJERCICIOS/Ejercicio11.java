/**
 * @author @George
 */
import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("Ingrese un número entero: ");
            int numero = entrada.nextInt();
            if (numero % 2 == 0) {
                System.out.println("PAR");
            } else {
                System.out.println("IMPAR");
            }
        }
    }
}

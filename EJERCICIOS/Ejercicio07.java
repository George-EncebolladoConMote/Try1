/**
 * @author  GEORGE 
 */
import java.util.Scanner;

public class Ejercicio07 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            int edad;
            do {
                System.out.print("Ingrese la edad (0 a 120): ");
                edad = entrada.nextInt();
                if (edad < 0 || edad > 120) {
                    System.out.println("Edad inválida. Intente nuevamente.");
                }
            } while (edad < 0 || edad > 120);
            System.out.println("Edad válida: " + edad);
        }
    }
}

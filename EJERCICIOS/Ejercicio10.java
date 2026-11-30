/**
 * @author  GEORGE
 */
import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("Ingrese la nota (0 a 10): ");
            double nota = entrada.nextDouble();
            if (nota >= 7 && nota <= 10) {
                System.out.println("Aprobado");
            } else if (nota >= 0 && nota < 7) {
                System.out.println("Reprobado");
            } else {
                System.out.println("Nota inválida");
            }
        }
    }
}

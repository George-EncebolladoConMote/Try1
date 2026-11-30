/**
 * @author  GEORGE 
 */
import java.util.Scanner;

public class Ejercicio05 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            int numero;
            do {
                System.out.print("Ingrese un número entero positivo: ");
                numero = entrada.nextInt();
            } while (numero <= 0);
            for (int contador = numero; contador >= 0; contador--) {
                System.out.println(contador);
            }
        }
    }
}

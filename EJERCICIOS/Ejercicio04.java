/**
 * @author  GEORGE
 */
import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            int numero;
            do {
                System.out.print("Ingrese un número entero positivo: ");
                numero = entrada.nextInt();
            } while (numero <= 0);
            int suma = 0;
            for (int contador = 1; contador <= numero; contador++) {
                suma += contador;
            }
            System.out.println("La suma desde 1 hasta " + numero + " es: " + suma);
        }
    }
}

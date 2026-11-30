/**
 * @author  GEORGE
 */
import java.util.Scanner;

public class Ejercicio08 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            final int numeroSecreto = 25;
            int numeroIngresado, intentos = 0;
            do {
                System.out.print("Adivine el número secreto: ");
                numeroIngresado = entrada.nextInt();
                intentos++;
                if (numeroIngresado != numeroSecreto) {
                    System.out.println("Incorrecto. Intente nuevamente.");
                }
            } while (numeroIngresado != numeroSecreto);
            System.out.println("¡Felicidades! Adivinó el número.");
            System.out.println("Cantidad de intentos: " + intentos);
        }
    }
}

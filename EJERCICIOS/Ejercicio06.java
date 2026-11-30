/**
 * @author  GEORGE
 */
import java.util.Scanner;

public class Ejercicio06 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            double nota, suma = 0, promedio;
            int cantidad = 0;
            System.out.print("Ingrese una calificación (negativa para terminar): ");
            nota = entrada.nextDouble();
            while (nota >= 0) {
                suma += nota;
                cantidad++;
                System.out.print("Ingrese otra calificación (negativa para terminar): ");
                nota = entrada.nextDouble();
            }   System.out.println("Cantidad de notas: " + cantidad);
            System.out.printf("Suma total: %.2f%n", suma);
            if (cantidad > 0) {
                promedio = suma / cantidad;
                System.out.printf("Promedio: %.2f%n", promedio);
            } else {
                System.out.println("No se ingresaron calificaciones.");
            }
        }
    }
}

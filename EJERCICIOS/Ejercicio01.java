/**
 * @author  GEORGE
 */
import java.util.Scanner;

public class Ejercicio01 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("Ingrese el código del vehículo (1-4): ");
            int codigoVehiculo = entrada.nextInt();
            switch (codigoVehiculo) {
                case 1 -> System.out.println("Motocicleta");
                case 2 -> System.out.println("Automóvil");
                case 3 -> System.out.println("Camioneta");
                case 4 -> System.out.println("Camión");
                default -> System.out.println("Código de vehículo inexistente");
            }
        }
    }
}

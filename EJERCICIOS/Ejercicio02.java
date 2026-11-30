/**
 * @author  GEORGE
 */
import java.util.Scanner;

public class Ejercicio02 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("Ingrese la categoría del cliente (1-4): ");
            int categoria = entrada.nextInt();
            System.out.print("Ingrese el valor de la compra: ");
            double valorCompra = entrada.nextDouble();
            double porcentajeDescuento;
            porcentajeDescuento = switch (categoria) {
                case 1 -> 0.20;
                case 2 -> 0.15;
                case 3 -> 0.10;
                case 4 -> 0.0;
                default -> -1;
            };
            if (porcentajeDescuento == -1) {
                System.out.println("Categoría inválida");
            } else {
                double descuento = valorCompra * porcentajeDescuento;
                double valorFinal = valorCompra - descuento;
                System.out.printf("Descuento aplicado: $%.2f%n", descuento);
                System.out.printf("Valor final a pagar: $%.2f%n", valorFinal);
            }
        }
    }
}

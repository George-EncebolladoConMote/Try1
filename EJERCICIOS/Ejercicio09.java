/**
 * @author  GEORGE
 */
import java.util.Scanner;

public class Ejercicio09 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            int opcion;
            do {
                System.out.println("----- MENÚ PRINCIPAL -----");
                System.out.println("1. Calcular área de un cuadrado");
                System.out.println("2. Calcular área de un triángulo");
                System.out.println("3. Mostrar tabla de multiplicar");
                System.out.println("4. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = entrada.nextInt();
                switch (opcion) {
                    case 1 -> {
                        System.out.print("Ingrese el lado del cuadrado: ");
                        double lado = entrada.nextDouble();
                        System.out.println("Área del cuadrado: " + (lado * lado));
                    }
                    case 2 -> {
                        System.out.print("Ingrese la base del triángulo: ");
                        double base = entrada.nextDouble();
                        System.out.print("Ingrese la altura del triángulo: ");
                        double altura = entrada.nextDouble();
                        System.out.println("Área del triángulo: " + ((base * altura) / 2));
                    }
                    case 3 -> {
                        System.out.print("Ingrese el número para la tabla: ");
                        int numero = entrada.nextInt();
                        for (int contador = 1; contador <= 10; contador++) {
                            System.out.println(numero + " x " + contador + " = " + (numero * contador));
                        }
                    }
                    case 4 -> System.out.println("Programa finalizado.");
                    default -> System.out.println("Opción inválida.");
                }
            } while (opcion != 4);
        }
    }
}

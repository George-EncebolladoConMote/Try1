package EJ.MATRICES;

/**
 * @author @George
 */
import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            int[][] matriz = new int[3][3];
            int mayor = Integer.MIN_VALUE;
            int menor = Integer.MAX_VALUE;
            
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print("Ingrese un numero: ");
                    matriz[i][j] = entrada.nextInt();
                    if (matriz[i][j] > mayor) {
                        mayor = matriz[i][j];
                    }
                    if (matriz[i][j] < menor) {
                        menor = matriz[i][j];
                    }
                }
            }
            
            System.out.println("El numero mayor es: " + mayor);
            System.out.println("El numero menor es: " + menor);
        }
    }
}

package EJ.MATRICES;

/**
 * @author @George
 */
import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            int[][] matriz = new int[3][3];
            int sumaDiagonal = 0;
            
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print("Ingrese un numero: ");
                    matriz[i][j] = entrada.nextInt();
                }
            }
            
            for (int i = 0; i < 3; i++) {
                sumaDiagonal += matriz[i][i];
            }
            
            System.out.println("La suma de la diagonal principal es: " + sumaDiagonal);
        }
    }
}

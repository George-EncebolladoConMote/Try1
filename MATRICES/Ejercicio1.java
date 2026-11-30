/**
 * @author GEORGE
 */
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            int[][] matriz = new int[3][3];
            
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print("Ingrese el valor de la fila " + (i + 1) + ", columna " + (j + 1) + ": ");
                    matriz[i][j] = entrada.nextInt();
                }
            }
            
            System.out.println("Matriz ingresada:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(matriz[i][j] + "\t");
                }
                System.out.println();
            }
        }
    }
}

package EJ.MATRICES;

/**
 * @author @George
 */
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            int[][] matriz = new int[3][3];
            
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print("Ingrese un numero: ");
                    matriz[i][j] = entrada.nextInt();
                }
            }
            
            for (int j = 0; j < 3; j++) {
                int sumaColumna = 0;
                for (int i = 0; i < 3; i++) {
                    sumaColumna += matriz[i][j];
                }
                System.out.println("Suma de la columna " + (j + 1) + ": " + sumaColumna);
            }
        }
    }
}

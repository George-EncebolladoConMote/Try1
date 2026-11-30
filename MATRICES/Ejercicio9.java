package EJ.MATRICES;

/**
 * @author @George
 */
import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            int[][] matriz = new int[4][4];
            int contadorPares = 0;
            
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print("Ingrese un numero: ");
                    matriz[i][j] = entrada.nextInt();
                    if (matriz[i][j] % 2 == 0) {
                        contadorPares++;
                    }
                }
            }
            
            System.out.println("Cantidad de numeros pares: " + contadorPares);
        }
    }
}

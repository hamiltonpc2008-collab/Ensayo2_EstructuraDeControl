/**
 *
 * @author PEÑA CONDOY
 */
import java.util.Scanner;

public class Ejercicio9 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Declaracion de variables
        int numero;

        // Entrada de datos
        System.out.println("=== TABLA DE MULTIPLICAR ===");
        System.out.print("Ingrese un numero entero: ");
        numero = entrada.nextInt();

        // Proceso
        for (int i = 1; i <= 12; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        entrada.close();
    }
}
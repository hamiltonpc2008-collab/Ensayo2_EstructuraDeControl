/**
 *
 * @author PEÑA CONDOY
 */
import java.util.Scanner;

public class Ejercicio11 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Declaracion de variables
        int numero;
        int mayor;
        int menor;

        // Entrada del primer numero
        System.out.println("=== NUMERO MAYOR Y MENOR ===");
        System.out.print("Ingrese el numero 1: ");
        numero = entrada.nextInt();

        mayor = numero;
        menor = numero;

        // Entrada de los otros 9 numeros
        for (int i = 2; i <= 10; i++) {
            System.out.print("Ingrese el numero " + i + ": ");
            numero = entrada.nextInt();

            if (numero > mayor) {
                mayor = numero;
            }

            if (numero < menor) {
                menor = numero;
            }
        }

        // Salida de resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Numero mayor: " + mayor);
        System.out.println("Numero menor: " + menor);

        entrada.close();
    }
}
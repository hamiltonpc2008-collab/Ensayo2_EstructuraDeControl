/**
 *
 * @author PEÑA CONDOY
 */
import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Declaracion de variables
        int numero;
        int suma = 0;
        double promedio;

        // Entrada de datos y proceso
        System.out.println("=== SUMA Y PROMEDIO ===");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el numero " + i + ": ");
            numero = entrada.nextInt();
            suma = suma + numero;
        }

        promedio = (double) suma / 10;

        // Salida de resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);

        entrada.close();
    }
}
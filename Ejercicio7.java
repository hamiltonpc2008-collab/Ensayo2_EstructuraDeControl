/**
 *
 * @author PEÑA CONDOY
 */
import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Declaración de variables
        int numero;
        int cantidad = 0;
        int suma = 0;

        // Entrada y proceso
        System.out.println("=== INGRESO DE NUMEROS POSITIVOS ===");

        System.out.print("Ingrese un numero: ");
        numero = entrada.nextInt();

        while (numero >= 0) {

            cantidad++;
            suma += numero;

            System.out.print("Ingrese otro numero: ");
            numero = entrada.nextInt();
        }

        // Salida de resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Cantidad de numeros ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);

        entrada.close();
    }
}
/**
 *
 * @author PEÑA CONDOY
 */
import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Declaración de variables
        int numero1, numero2;
        int suma, resta, multiplicacion, residuo;
        double division;

        // Entrada de datos
        System.out.println("=== OPERACIONES BASICAS ===");

        System.out.print("Ingrese el primer numero entero: ");
        numero1 = entrada.nextInt();

        System.out.print("Ingrese el segundo numero entero: ");
        numero2 = entrada.nextInt();

        // Procesos
        suma = numero1 + numero2;
        resta = numero1 - numero2;
        multiplicacion = numero1 * numero2;
        division = (double) numero1 / numero2;
        residuo = numero1 % numero2;

        // Salida de resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicacion: " + multiplicacion);
        System.out.println("Division: " + division);
        System.out.println("Residuo: " + residuo);

        entrada.close();
    }
}


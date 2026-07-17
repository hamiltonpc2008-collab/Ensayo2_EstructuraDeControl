/**
 *
 * @author PEÑA CONDOY
 */
import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Declaración de variables
        int edad;

        // Entrada de datos
        System.out.println("=== VERIFICAR MAYOR DE EDAD ===");
        System.out.print("Ingrese su edad: ");
        edad = entrada.nextInt();

        // Proceso
        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        }

        entrada.close();
    }
}
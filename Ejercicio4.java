/**
 *
 * @author PEÑA CONDOY
 */
import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Declaración de variables
        double nota;

        // Entrada de datos
        System.out.println("=== VERIFICAR APROBACION ===");
        System.out.print("Ingrese la nota del estudiante: ");
        nota = entrada.nextDouble();

        // Proceso
        if (nota >= 7) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }

        entrada.close();
    }
}
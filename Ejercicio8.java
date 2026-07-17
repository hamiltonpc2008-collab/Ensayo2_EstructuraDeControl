/**
 *
 * @author PEÑA CONDOY
 */
import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Declaracion de variables
        String contrasena;

        // Entrada y proceso
        System.out.println("=== VERIFICAR CONTRASENA ===");

        System.out.print("Ingrese la contrasena: ");
        contrasena = entrada.nextLine();

        while (!contrasena.equals("java2026")) {
            System.out.print("Contrasena incorrecta. Intente nuevamente: ");
            contrasena = entrada.nextLine();
        }

        // Salida
        System.out.println("Acceso concedido.");

        entrada.close();
    }
}
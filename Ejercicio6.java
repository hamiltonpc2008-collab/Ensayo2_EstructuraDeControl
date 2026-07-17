/**
 *
 * @author PEÑA CONDOY
 */
import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Declaración de variables
        int numero;

        // Entrada de datos
        System.out.println("=== DIAS DE LA SEMANA ===");
        System.out.print("Ingrese un numero del 1 al 7: ");
        numero = entrada.nextInt();

        // Proceso
        switch (numero) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sábado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Numero no valido.");
                break;
        }

        entrada.close();
    }
}
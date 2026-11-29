import java.util.Scanner;

/**
 * @author Patrick Josue Llanos Zambrano
 */
public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero, cantidad = 0, suma = 0;

        System.out.print("Ingrese un numero: ");
        numero = sc.nextInt();

        while (numero >= 0) {
            cantidad++;
            suma += numero;
            System.out.print("Ingrese otro numero: ");
            numero = sc.nextInt();
        }

        System.out.println("Cantidad de numeros ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);
        sc.close();
    }
}

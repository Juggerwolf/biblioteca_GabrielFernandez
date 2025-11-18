import java.util.Scanner;

public class Suma2num {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        int num1 = teclado.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int num2 = teclado.nextInt();

        int suma = num1 + num2;
        System.out.println("El resultado de la suma es: " + suma);
    }
}

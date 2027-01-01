package nivel3.ex041_par_ou_impar;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ParOuImpar {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("==== Par ou Ímpar? ====");
            for (int i = 1; i <= 5; i++) {
                System.out.print("Digite o " + i + "º número: ");
                int numero = scanner.nextInt();

                if (numero % 2 == 0) {
                    System.out.println(numero + " é par");
                } else {
                    System.out.println(numero + " é ímpar");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida! Digite apenas números inteiros.");
        }
    }
}

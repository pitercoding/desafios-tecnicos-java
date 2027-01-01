package nivel3.ex033_divisores;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Divisores {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Informe um número: ");
            int numero = scanner.nextInt();

            System.out.print("Divisores de " + numero + ": ");
            for (int i = 1; i <= numero; i++) {
                if (numero % i == 0) {
                    System.out.print(i + " ");
                }
            }

        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida! Digite apenas números inteiros.");
        }
    }
}

package nivel3.ex032_soma_digitos;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SomaDigitos {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Informe um número: ");
            int numero = Math.abs(scanner.nextInt());
            int soma = 0;

            while (numero > 0) {
                soma += numero % 10;
                numero /= 10;
            }

            System.out.println("Soma dos dígitos: " + soma);
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida! Somente números inteiros são aceitos.");
        }
    }
}

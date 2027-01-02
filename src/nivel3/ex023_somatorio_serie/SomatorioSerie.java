package nivel3.ex023_somatorio_serie;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SomatorioSerie {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Informe um número inteiro: ");
            int numero = scanner.nextInt();
            double soma = 0;

            for (int i = 1; i <= numero; i++) {
                soma = soma + 1.0 / i;
            }

            System.out.println("Soma: " + soma);
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida! Somente números inteiros são aceitos.");
        }
    }
}

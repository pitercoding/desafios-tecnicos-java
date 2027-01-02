package nivel3.ex049_sequencia_alternada;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SequenciaAlternada {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Informe um número: ");
            int numero = scanner.nextInt();

            for (int i = 1; i <= numero; i++) {
                if (i % 2 == 0) {
                    System.out.print(-i + " ");
                } else {
                    System.out.print(i  + " ");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida! Somente números inteiros são aceitos.");
        }
    }
}

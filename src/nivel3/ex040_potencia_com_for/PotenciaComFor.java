package nivel3.ex040_potencia_com_for;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PotenciaComFor {
    public static void main(String[] args) {
        try(Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== X elevado a Y ====");

            System.out.print("Digite a base: ");
            int base = scanner.nextInt();

            System.out.print("Digite o expoente: ");
            int expoente = scanner.nextInt();

            int resultado = 1;

            for (int i = 0; i < expoente; i++) {
                resultado = resultado * base;
            }

            System.out.println(base + " elevado a " + expoente + " = " + resultado);

        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida! Somente números inteiros são aceitos.");
        }
    }
}

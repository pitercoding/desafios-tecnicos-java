package nivel2.ex094_fatorial_biginteger;

import java.math.BigInteger;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=====  F A T O R I A L =====");
            System.out.print("Digite um número inteiro não negativo: ");
            int numero = scanner.nextInt();

            BigInteger resultado = calcularFatorial(numero);

            System.out.println(numero + "! = " + resultado);
            System.out.println("Quantidade de dígitos: " + resultado.toString().length());
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida! Digite apenas números inteiros.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static BigInteger calcularFatorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Não existe fatorial de número negativo!");
        }

        BigInteger fatorial = BigInteger.ONE;

        for (int i = 2; i <= n; i++) {
            fatorial = fatorial.multiply(BigInteger.valueOf(i));
        }

        return fatorial;
    }
}

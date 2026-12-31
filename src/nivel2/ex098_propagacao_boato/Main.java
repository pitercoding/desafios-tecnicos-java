package nivel2.ex098_propagacao_boato;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] nomes = {"Ana", "Bruno", "Carla", "Diego", "Elisa"};

        int[][] rede = {
                {0, 1, 1, 0, 0},  // Ana
                {1, 0, 0, 1, 0},  // Bruno
                {1, 0, 0, 0, 0},  // Carla
                {0, 1, 0, 0, 1},  // Diego
                {0, 0, 0, 1, 0}   // Elisa
        };

        for (int pessoa = 0; pessoa < nomes.length; pessoa++) {
            mostrarConhecidos(pessoa, rede, nomes);
        }

        boolean[] sabe = new boolean[nomes.length];  // todos começam com false
        sabe[0] = true;                              // Ana inventa o boato

        int rodada = 0;
        boolean mudou = true;

        while (mudou) {
            System.out.print("Rodada " + rodada + ": ");
            mostrarQuemSabe(sabe, nomes);

            boolean[] proximo = simularRodada(rede, sabe);
            mudou = !Arrays.equals(sabe, proximo);
            sabe = proximo;
            rodada++;
        }

        System.out.println("O boato parou de se espalhar.");
    }

    private static void mostrarConhecidos(int pessoa, int[][] rede, String[] nomes) {
        System.out.print(nomes[pessoa] + " conhece: ");

        for (int outra = 0; outra < nomes.length; outra++) {
            if (rede[pessoa][outra] == 1){
                System.out.print(nomes[outra] + " ");
            }
        }

        System.out.println();
    }

    private static boolean[] simularRodada(int[][] rede, boolean[] sabe) {
        boolean[] novo = sabe.clone();

        for (int pessoa = 0; pessoa < sabe.length; pessoa++) {
            if (sabe[pessoa]) {
                for (int outra = 0; outra < sabe.length ; outra++) {
                    if (rede[pessoa][outra] == 1) {
                        novo[outra] = true;
                    }
                }
            }
        }

        return novo;
    }

    private static void mostrarQuemSabe(boolean[] sabe, String[] nomes) {
        for (int i = 0; i < nomes.length; i++) {
            if (sabe[i]) {
                System.out.print(nomes[i] + " ");
            }
        }
        System.out.println();
    }

}

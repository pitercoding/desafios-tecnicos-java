package nivel2.ex100_menor_numero_conexoes;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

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

        int origem = 0;   // Ana
        int destino = 4;  // Elisa

        int conexoes = calcularConexoes(rede, origem, destino);

        System.out.println("De " + nomes[origem] + " até " + nomes[destino] + ": " + conexoes + " conexões");
    }

    private static int calcularConexoes(int[][] rede, int origem, int destino) {
        int[] distancia = new int[rede.length];
        Arrays.fill(distancia, -1);   // ninguém foi visitado ainda
        distancia[origem] = 0;

        Queue<Integer> fila = new LinkedList<>();
        fila.add(origem);

        while (!fila.isEmpty()) {
            int pessoa = fila.poll();

            for (int outra = 0; outra < rede.length; outra++) {
                if (rede[pessoa][outra] == 1 && distancia[outra] == -1) {
                    distancia[outra] = distancia[pessoa] + 1;
                    fila.add(outra);
                }
            }
        }

        return distancia[destino];
    }
}
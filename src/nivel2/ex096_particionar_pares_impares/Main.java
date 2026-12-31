package nivel2.ex096_particionar_pares_impares;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(1, 2, 3, 4, 5, 6);

        Map<Boolean, List<Integer>> resultado = particionar(numeros);

        System.out.println("Pares :" + resultado.get(true));
        System.out.println("Impares :" + resultado.get(false));
    }

    private static Map<Boolean, List<Integer>> particionar(List<Integer> numeros) {
        return numeros.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
    }
}

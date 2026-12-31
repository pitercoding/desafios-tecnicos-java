package nivel2.ex095_string_para_integer;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> textos = List.of("10", "20", "30");

        List<Integer> numeros = converterParaInteiros(textos);

        System.out.println("Textos: " + textos);
        System.out.println("Números: " + numeros);

        System.out.println(textos.get(0) + textos.get(1));
        System.out.println(numeros.get(0) + numeros.get(1));
    }

    private static List<Integer> converterParaInteiros(List<String> textos) {
        return textos.stream().map(Integer::parseInt).toList();
    }
}

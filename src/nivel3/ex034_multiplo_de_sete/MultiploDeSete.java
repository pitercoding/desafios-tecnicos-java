package nivel3.ex034_multiplo_de_sete;

public class MultiploDeSete {
    public static void main(String[] args) {
        int num = 101;

        while (num % 7 != 0) {
            num++;
        }

        System.out.println("Primeiro múltiplo de 7 maior que 100: " + num);
    }
}

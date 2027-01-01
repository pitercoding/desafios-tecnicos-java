package nivel3.ex053_produto_impares;

public class ProdutoImpares {
    public static void main(String[] args) {
        int produto = 1;

        for (int i = 1; i <= 15; i++) {
            if (i % 2 != 0) {
                produto = produto * i;
            }
        }
        System.out.println("Produto dos ímpares de 1 a 15: " + produto);
    }
}

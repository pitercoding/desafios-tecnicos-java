package nivel2.ex097_classe_fracao;

public class Main {
    public static void main(String[] args) {
        Fracao a = new Fracao(1, 2);
        Fracao b = new Fracao(3, 4);

        System.out.println("Multiplicação: " + a + " x " + b + " = " + a.multiplicar(b));

        Fracao c = new Fracao(1, 3);
        System.out.println("Adição: " + a + " + " + c + " = " + a.somar(c));
    }
}
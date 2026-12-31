package nivel2.ex097_classe_fracao;

public class Fracao {
    private final int numerador;
    private final int denominador;

    public Fracao(int numerador, int denominador) {
        if (denominador == 0) {
            throw new IllegalArgumentException("O denominador não pode ser zero!");
        }
        this.numerador = numerador;
        this.denominador = denominador;
    }

    public Fracao multiplicar(Fracao outra) {
        int novoNumerador = this.numerador * outra.numerador;
        int novoDenominador = this.denominador * outra.denominador;
        return new Fracao(novoNumerador, novoDenominador);
    }

    public Fracao somar(Fracao outra) {
        int parteA = this.numerador * outra.denominador;             // 1 x 4 = 4
        int parteB = outra.numerador * this.denominador;             // 3 x 2 = 6
        int novoNumerador = parteA + parteB;                         // 4 + 6 = 10
        int novoDenominador = this.denominador * outra.denominador;  // 2 x 4 = 8
        return new Fracao(novoNumerador, novoDenominador);
    }

    @Override
    public String toString() {
        return numerador + "/" + denominador;
    }
}
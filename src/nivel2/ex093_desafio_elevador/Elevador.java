package nivel2.ex093_desafio_elevador;

public class Elevador {
    private int andarAtual;
    private int totalAndares;
    private int capacidade;
    private int pessoasPresentes;

    public Elevador(int capacidade, int totalAndares) {
        this.capacidade = capacidade;
        this.totalAndares = totalAndares;
        this.andarAtual = 0;
        this.pessoasPresentes = 0;
    }

    public void entrar() {
        if (pessoasPresentes < capacidade) {
            pessoasPresentes++;
            System.out.println("Pessoa entrou no elevador.");
        } else {
            System.out.println("Elevador lotado!");
        }
    }

    public void sair() {
        if (pessoasPresentes > 0) {
            pessoasPresentes--;
            System.out.println("Pessoa saiu do elevador.");
        } else {
            System.out.println("O elevador está vazio!");
        }
    }

    public void subir() {
        if (pessoasPresentes == 0) {
            System.out.println("O elevador está vazio. Não pode subir!");
        } else if (andarAtual < totalAndares) {
            andarAtual++;
            System.out.println("Subindo para o andar " + andarAtual);
        } else {
            System.out.println("O elevador já está no último andar!");
        }
    }

    public void descer() {
        if (pessoasPresentes == 0) {
            System.out.println("O elevador está vazio. Não pode descer!");
        } else if (andarAtual > 0) {
            andarAtual--;
            System.out.println("Descendo para o andar " + andarAtual);
        } else {
            System.out.println("O elevador já está no térreo!");
        }
    }

    public int getAndarAtual() {
        return andarAtual;
    }

    public int getTotalAndares() {
        return totalAndares;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public int getPessoasPresentes() {
        return pessoasPresentes;
    }
}

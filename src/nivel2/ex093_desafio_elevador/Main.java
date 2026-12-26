package nivel2.ex093_desafio_elevador;

public class Main {
    public static void main(String[] args) {
        Elevador elevador = new Elevador(5, 10);

        // Consultando informações
        System.out.println("Andar: " + elevador.getAndarAtual());
        System.out.println("Pessoas: " + elevador.getPessoasPresentes());

        // Tentando subir vazio
        elevador.subir();

        // Entrando pessoas
        elevador.entrar();
        elevador.entrar();

        // Movimentando
        elevador.subir();
        elevador.subir();

        // Consultando novamente
        System.out.println("Andar: " + elevador.getAndarAtual());
        System.out.println("Pessoas: " + elevador.getPessoasPresentes());
    }
}

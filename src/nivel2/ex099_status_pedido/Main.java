package nivel2.ex099_status_pedido;

public class Main {
    public static void main(String[] args) {
        for (StatusPedido status : StatusPedido.values()) {
            System.out.println(status + ": " + status.getDescricao());
        }

        StatusPedido status = StatusPedido.CRIADO;

        while (status != StatusPedido.ENTREGUE) {
            System.out.println(status + " -> " + status.proximo());
            status = status.proximo();   // avança para o próximo
        }

        System.out.println("Final: " + status.getDescricao());
    }
}

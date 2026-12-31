package nivel2.ex099_status_pedido;

public enum StatusPedido {
    CRIADO("Pedido criado"),
    PAGO("Pagamento confirmado"),
    ENVIADO("Pedido enviado"),
    ENTREGUE("Pedido entregue");

    private final String descricao;

    StatusPedido(String descricao) {
        this.descricao = descricao;
    }

    public StatusPedido proximo() {
        return switch (this) {
            case CRIADO -> PAGO;
            case PAGO -> ENVIADO;
            case ENVIADO, ENTREGUE -> ENTREGUE;
        };
    }

    public String getDescricao() {
        return descricao;
    }
}

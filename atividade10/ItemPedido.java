public class ItemPedido {
    Produto produto;
    int quantidade;
    double precoUnitario; // preco congelado no momento do pedido

    ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = produto.preco;
    }

    double subtotal() {
        return quantidade * precoUnitario;
    }

    public String toString() {
        return String.format("  %s x%d @ R$ %.2f = R$ %.2f",
                produto.nome, quantidade, precoUnitario, subtotal());
    }
}

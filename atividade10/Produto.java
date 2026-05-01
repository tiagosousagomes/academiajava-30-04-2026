public class Produto {
    String sku, nome, categoria;
    double preco;
    int estoque;

    Produto(String sku, String nome, String categoria, double preco, int estoque) {
        this.sku = sku;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String toString() {
        return String.format("SKU: %s | %s | %s | R$ %.2f | Estoque: %d",
                sku, nome, categoria, preco, estoque);
    }
}

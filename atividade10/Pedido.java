import java.util.ArrayList;
import java.util.List;

public class Pedido {
    static int contadorId = 1;

    String id;
    String clienteId;
    List<ItemPedido> itens = new ArrayList<>();
    // Status possiveis: PENDENTE, RESERVADO, PAGO, FALHOU, CANCELADO
    String status = "PENDENTE";

    Pedido(String clienteId) {
        this.id = "PED-" + (contadorId++);
        this.clienteId = clienteId;
    }

    double getTotal() {
        double total = 0;
        for (ItemPedido item : itens) total += item.subtotal();
        return total;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Pedido: %s | Cliente: %s | Status: %s | Total: R$ %.2f\n",
                id, clienteId, status, getTotal()));
        for (ItemPedido item : itens) sb.append(item).append("\n");
        return sb.toString();
    }
}

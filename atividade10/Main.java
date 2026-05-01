import java.util.*;

public class Main {
    static List<Produto> produtos = new ArrayList<>();
    static List<Cliente> clientes = new ArrayList<>();
    static List<Pedido>  pedidos  = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("----------------------------------------");
        System.out.println("           ACCSTORE >            ");
        System.out.println("----------------------------------------");

        while (true) {
            System.out.println("\n--- MENU ACCSTORE > ---");
            System.out.println();

            System.out.println("1. Adicionar produto");
            System.out.println("2. Listar produtos");
            System.out.println("3. Adicionar cliente");
            System.out.println("4. Criar pedido");
            System.out.println("5. Reservar estoque");
            System.out.println("6. Pagar pedido");
            System.out.println("7. Cancelar pedido");
            System.out.println("8. Listar pedidos");
            System.out.println("9. Relatorios");
            System.out.println("0. Sair");
            System.out.print("Opcao: ");

            String opcao = sc.nextLine().trim();

            switch (opcao) {
                case "1" -> adicionarProduto();
                case "2" -> listarProdutos();
                case "3" -> adicionarCliente();
                case "4" -> criarPedido();
                case "5" -> reservarEstoque();
                case "6" -> pagarPedido();
                case "7" -> cancelarPedido();
                case "8" -> listarPedidos();
                case "9" -> relatorios();
                case "0" -> { System.out.println("Fechando ACCstore >."); return; }
                default  -> System.out.println("Opcao invalida.");
            }
        }
    }

    static void adicionarProduto() {
        System.out.print("SKU: "); String sku  = sc.nextLine().trim().toUpperCase();
        System.out.print("Nome: "); String nome = sc.nextLine().trim();
        System.out.print("Categoria: "); String cat  = sc.nextLine().trim();
        System.out.print("Preco: "); double preco = Double.parseDouble(sc.nextLine().replace(",", "."));
        System.out.print("Estoque: "); int estoque  = Integer.parseInt(sc.nextLine().trim());

        // verifica SKU duplicado
        for (Produto p : produtos) {
            if (p.sku.equals(sku)) { System.out.println("SKU ja existente!"); return; }
        }

        produtos.add(new Produto(sku, nome, cat, preco, estoque));
        System.out.println("Produto cadastrado!");
    }

    static void listarProdutos() {

        if (produtos.isEmpty()) { System.out.println("Nenhum produto cadastrado.");
            return;
        }

        System.out.print("Ordenar por [1] SKU  [2] Preco: ");
        String ord = sc.nextLine().trim();

        List<Produto> lista = new ArrayList<>(produtos);
        if (ord.equals("2"))
            lista.sort(Comparator.comparingDouble(p -> p.preco));
        else
            lista.sort(Comparator.comparing(p -> p.sku));

        System.out.println();
        for (Produto p : lista) System.out.println(p);
    }

    static void adicionarCliente() {
        System.out.print("ID: ");     String id    = sc.nextLine().trim().toUpperCase();
        System.out.print("Nome: ");   String nome  = sc.nextLine().trim();
        System.out.print("Email: ");  String email = sc.nextLine().trim();

        for (Cliente c : clientes) {
            if (c.id.equals(id)) { System.out.println("ID ja cadastrado!"); return; }
        }

        clientes.add(new Cliente(id, nome, email));
        System.out.println("Cliente cadastrado!");
    }

    static void criarPedido() {
        System.out.print("ID do cliente: ");
        String clienteId = sc.nextLine().trim().toUpperCase();

        // verifica se cliente existe
        boolean achou = false;
        for (Cliente c : clientes) { if (c.id.equals(clienteId)) { achou = true; break; } }
        if (!achou) { System.out.println("Cliente nao encontrado."); return; }

        Pedido pedido = new Pedido(clienteId);

        System.out.println("Adicione itens. Digite 'encerrar' para encerrar.");
        while (true) {
            System.out.print("SKU do produto (ou 'encerrar'): ");
            String sku = sc.nextLine().trim().toUpperCase();
            if (sku.equals("ENCERRAR")) break;

            Produto produto = null;
            for (Produto p : produtos) { if (p.sku.equals(sku)) { produto = p; break; } }
            if (produto == null) { System.out.println("Produto nao encontrado."); continue; }

            System.out.print("Quantidade: ");
            int qtd = Integer.parseInt(sc.nextLine().trim());

            pedido.itens.add(new ItemPedido(produto, qtd));
            System.out.printf("Adicionado: %s x%d%n", produto.nome, qtd);
        }

        if (pedido.itens.isEmpty()) { System.out.println("Nenhum item adicionado. Pedido cancelado."); return; }

        pedidos.add(pedido);
        System.out.println("\nPedido criado: " + pedido.id);
        System.out.printf("Total: R$ %.2f%n", pedido.getTotal());
    }

    static void reservarEstoque() {
        Pedido pedido = buscarPedido();
        if (pedido == null) return;

        if (!pedido.status.equals("PENDENTE")) {
            System.out.println("Pedido precisa estar PENDENTE. Status atual: " + pedido.status);
            return;
        }

        // verifica estoque de todos os itens
        for (ItemPedido item : pedido.itens) {
            if (item.produto.estoque < item.quantidade) {
                System.out.println("Estoque insuficiente para: " + item.produto.nome
                        + " (disponivel: " + item.produto.estoque + ", pedido: " + item.quantidade + ")");
                return;
            }
        }

        for (ItemPedido item : pedido.itens) {
            item.produto.estoque -= item.quantidade;
        }

        pedido.status = "RESERVADO";
        System.out.println("Estoque reservado! Pedido: " + pedido.id + " -> RESERVADO");
    }

    static void pagarPedido() {
        Pedido pedido = buscarPedido();
        if (pedido == null) return;

        if (!pedido.status.equals("RESERVADO")) {
            System.out.println("O pedido precisa estar RESERVADO. Status atual: " + pedido.status);
            return;
        }

        System.out.print("Pagamento aprovado? [sim/não]: ");
        String resp = sc.nextLine().trim().toLowerCase();

        if (resp.equals("sim")) {
            pedido.status = "PAGO";
            System.out.printf("Pagamento aprovado! Total: R$%.2f%n", pedido.getTotal());
        } else {
            pedido.status = "FALHOU";
            System.out.println("Pagamento recusado. Status: FALHOU");

        }
    }

    static void cancelarPedido() {
        Pedido pedido = buscarPedido();
        if (pedido == null) return;

        if (pedido.status.equals("PAGO")) {
            System.out.println("Nao e possivel cancelar um pedido ja PAGO.");
            return;
        }
        if (pedido.status.equals("CANCELADO")) {
            System.out.println("Pedido ja esta CANCELADO.");
            return;
        }

        // devolve estoque se havia reserva
        if (pedido.status.equals("RESERVADO") || pedido.status.equals("FALHOU")) {
            for (ItemPedido item : pedido.itens) {
                item.produto.estoque += item.quantidade;
            }
            System.out.println("Estoque devolvido.");
        }

        pedido.status = "CANCELADO";
        System.out.println("Pedido " + pedido.id + " cancelado.");
    }

    static void listarPedidos() {
        if (pedidos.isEmpty()) { System.out.println("Nenhum pedido cadastrado."); return; }
        for (Pedido p : pedidos) System.out.println(p);
    }
    static void relatorios() {
        System.out.println("\n--- RELATORIOS ---");

        // Faturamento total
        double faturamento = 0;
        for (Pedido p : pedidos) {
            if (p.status.equals("PAGO")) faturamento += p.getTotal();
        }
        System.out.printf("\n1. Faturamento total " +
                ": R$ %.2f%n", faturamento);

        // Top 3 produtos mais vendidos
        Map<String, Integer> vendas = new HashMap<>();
        for (Pedido p : pedidos) {
            if (!p.status.equals("PAGO")) continue;
            for (ItemPedido item : p.itens) {
                vendas.merge(item.produto.nome, item.quantidade, Integer::sum);
            }
        }

        System.out.println("\n2. Top 3 produtos mais vendidos " +
                ":");
        if (vendas.isEmpty()) {
            System.out.println("   Nenhum pedido PAGO.");
        } else {
            // ordena por quantidade
            List<Map.Entry<String, Integer>> lista = new ArrayList<>(vendas.entrySet());
            lista.sort((a, b) -> b.getValue() - a.getValue());
            int pos = 1;
            for (int i = 0; i < Math.min(3, lista.size()); i++) {
                System.out.printf("   %do: %s — %d unidades%n", pos++, lista.get(i).getKey(), lista.get(i).getValue());
            }
        }

        // Faturamento por categoria
        Map<String, Double> porCategoria = new HashMap<>();
        for (Pedido p : pedidos) {
            if (!p.status.equals("PAGO")) continue;
            for (ItemPedido item : p.itens) {
                porCategoria.merge(item.produto.categoria, item.subtotal(), Double::sum);
            }
        }

        System.out.println("\n3. Faturamento por categoria " +
                ":");
        if (porCategoria.isEmpty()) {
            System.out.println("   Nenhum pedido PAGO.");
        } else {
            for (Map.Entry<String, Double> e : porCategoria.entrySet()) {
                System.out.printf("   %s: R$ %.2f%n", e.getKey(), e.getValue());
            }
        }

        // Clientes com mais pedidos
        Map<String, Integer> pedidosPorCliente = new HashMap<>();
        for (Pedido p : pedidos) {
            pedidosPorCliente.merge(p.clienteId, 1, Integer::sum);
        }

        System.out.println("\n4. Clientes com mais pedidos:");
        if (pedidosPorCliente.isEmpty()) {
            System.out.println(" Nenhum pedido registrado.");
        } else {
            List<Map.Entry<String, Integer>> ranking = new ArrayList<>(pedidosPorCliente.entrySet());
            ranking.sort((a, b) -> b.getValue() - a.getValue());
            for (Map.Entry<String, Integer> e : ranking) {
                System.out.printf("   %s — %d pedido(s)%n", e.getKey(), e.getValue());
            }
        }
    }

    static Pedido buscarPedido() {
        System.out.print("ID do pedido: ");
        String id = sc.nextLine().trim().toUpperCase();
        for (Pedido p : pedidos) {
            if (p.id.equalsIgnoreCase(id)) return p;
        }
        System.out.println("Pedido nao encontrado: " + id);
        return null;
    }
}

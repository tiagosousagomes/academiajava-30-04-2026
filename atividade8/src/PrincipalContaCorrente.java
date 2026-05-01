import java.util.Scanner;

public class PrincipalContaCorrente {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Cadastro do usuário na ACCBANK >
        System.out.println("========================================");
        System.out.println("     BEM-VINDO AO BANCO ACCBANK >       ");
        System.out.println("========================================");
        System.out.println("Crie sua conta agora preenchendo os dados abaixo:\n");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Sobrenome: ");
        String sobrenome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        // Cria o cliente e a conta com saldo inicial de R$ 300,00
        Cliente cliente = new Cliente(nome, sobrenome, cpf);
        ContaCorrente minhaConta = new ContaCorrente(1001, "Conta de " + nome, 300.00, cliente);

        // Conta secudaria para transferencias
        Cliente clienteDestino = new Cliente("Banco", "Reserva", "000.000.000-00");
        ContaCorrente minhaContaSecundaria = new ContaCorrente(1002, "Conta Reserva", 0, clienteDestino);

        System.out.println("\nSua conta foi criada! você inicará com R$300,00 de saldo.");


        // 2. Menu ACCBANK >

        int opcao = -1;

        while (opcao != 5) {

            exibirMenu();

            System.out.print("Escolha uma opcao: ");


            if (!scanner.hasNextInt()) {
                System.out.println("OPÇÃO NÃO ENCONTRADA: Digite apenas o numero da opcao.");
                scanner.nextLine();
                continue;
            }

            opcao = scanner.nextInt();
            scanner.nextLine();
            System.out.println();

            switch (opcao) {

                case 1: // Depositar
                    System.out.print("Valor para depositar: R$ ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("[ERRO] Valor invalido.");
                        scanner.nextLine();
                        break;
                    }
                    double valorDeposito = scanner.nextDouble();
                    scanner.nextLine();
                    minhaConta.depositar(valorDeposito);
                    break;

                case 2: // Sacar
                    System.out.print("Valor para sacar: R$ ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("[ERRO] Valor invalido.");
                        scanner.nextLine();
                        break;
                    }
                    double valorSaque = scanner.nextDouble();
                    scanner.nextLine();
                    minhaConta.sacar(valorSaque);
                    break;

                case 3: // Transferir
                    System.out.println("Conta destino disponivel: " +
                            minhaContaSecundaria.getNumero() + " - " + minhaContaSecundaria.getNome());
                    System.out.print("Valor para transferir: R$ ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("[ERRO] Valor invalido.");
                        scanner.nextLine();
                        break;
                    }
                    double valorTransferencia = scanner.nextDouble();
                    scanner.nextLine();
                    minhaConta.transferir(minhaContaSecundaria, valorTransferencia);
                    break;

                case 4: // Extrato
                    minhaConta.exibirExtrato();
                    break;

                case 5: // Sair
                    System.out.println("Até logo. ACCBANK > !");
                    break;

                default:
                    System.out.println("AVISO: Opcao invalida. Escolha entre 1 e 5.");
            }

            System.out.println();
        }

        scanner.close();
    }
    private static void exibirMenu() {
        System.out.println("----------------------------------------");
        System.out.println("           MENU ACCBANK >            ");
        System.out.println("----------------------------------------");
        System.out.println("  1 - Depositar");
        System.out.println("  2 - Sacar");
        System.out.println("  3 - Transferir");
        System.out.println("  4 - Ver Extrato");
        System.out.println("  5 - Sair");
        System.out.println("----------------------------------------");
    }
}

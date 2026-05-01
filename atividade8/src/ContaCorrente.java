import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class ContaCorrente {

    //atributos da conta corrente
    private int numero;
    private String nome;
    private double saldo;
    private LocalDate data;
    private Cliente cliente;

    public ContaCorrente(int numero, String nome, double saldo, Cliente cliente) {
        this.numero      = numero;
        this.nome        = nome;
        this.saldo       = saldo;
        this.cliente     = cliente;
        this.data        = LocalDate.now();
    }

    public int getNumero() {
        return numero;
    }

    public String getNome() {
        return nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public LocalDate getData() {
        return data;
    }

    public Cliente getCliente() {
        return cliente;
    }

    // Metodo depositar saldo na conta
    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("FALHA AO DEPOSITAR: O valor do depósito deve ser positivo.");
            return;
        }
        saldo += valor;
        System.out.printf("DEPÓSITO REALIZADO: R$%.2f depositado na conta %d.%n", valor, numero);
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
    }

    // Metodo Retirar saldo da conta
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("FALHA NO SAQUE: O valor do saque deve ser positivo.");
            return;
        }

        if (valor > saldo) {
            System.out.printf("SAQUE RECUSADO: Saldo insuficiente na conta %d.%n", numero);
        } else {
            saldo -= valor;
            System.out.printf("SAQUE: R$%.2f sacado da conta %d.%n", valor, numero);
        }

        System.out.printf("Saldo atual: R$%.2f%n", saldo);
    }

    // Metodo Transferir saldo da conta
    public void transferir(ContaCorrente minhaContaSecundaria, double valor) {
        if (valor <= 0) {
            System.out.println("FALHA NA TRANSFERÊNCIA: O valor da transferência deve ser positivo.");
            return;
        }

        // Valor total após a transferencia
        double saldoRestante = this.saldo - valor;

        if (saldoRestante < 0) {
            System.out.printf("TRANSFERÊNCIA CANCELADA: Saldo insuficiente na conta %d.%n", this.numero);
            System.out.printf("  Saldo disponível : R$%.2f%n", this.saldo);
            System.out.printf("  Valor solicitado : R$%.2f%n", valor);
            return;
        }

        this.saldo        = saldoRestante;
        minhaContaSecundaria.saldo += valor;

        System.out.printf("TRANSFERÊNCIA REALIZADA: R$%.2f enviado da conta %d para a conta %d.%n",
                valor, this.numero, minhaContaSecundaria.numero);
        System.out.printf("  Saldo conta %d (origem) : R$%.2f%n", this.numero, this.saldo);
        System.out.printf("  Saldo conta %d (destino): R$%.2f%n", minhaContaSecundaria.numero, minhaContaSecundaria.saldo);
    }


    // Metodo Exibir extrato da conta
    public void exibirExtrato() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("========================================");
        System.out.println("          EXTRATO DA CONTA              ");
        System.out.println("========================================");
        System.out.println("Número da conta : " + numero);
        System.out.println("Nome da conta   : " + nome);
        System.out.printf( "Saldo da conta  : R$%.2f%n", saldo);
        System.out.println("Data de abertura: " + data.format(formatter));
        System.out.println("----------------------------------------");
        cliente.exibirDados();
        System.out.println("========================================");
    }
}

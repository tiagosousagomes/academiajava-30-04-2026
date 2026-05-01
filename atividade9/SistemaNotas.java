import java.util.ArrayList;
import java.util.Scanner;

public class SistemaNotas {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Aluno> listaAlunos = new ArrayList<>();

     //Lança a exceção recebida
    static <T> T lancar(RuntimeException excecao) {
        throw excecao;
    }

    //Adiciona um aluno à lista se a condição for true.
    static void adicionarSe(ArrayList<Aluno> lista, Aluno aluno, boolean condicao) {
        int vezes = condicao ? 1 : 0;
        for (int j = 0; j < vezes; j++) {
            lista.add(aluno);
        }
    }


    public static void main(String[] args) {
        System.out.println("----------------------------------------");
        System.out.println("           PARAIBA ACCADEMY >            ");
        System.out.println("----------------------------------------");

        System.out.println("   --- SISTEMA DE NOTAS ACCademy > ---");
        System.out.println();

        System.out.print("total de alunos para cadastro? ");
        int quantidade = lerInteiro();

        for (int i = 0; i < quantidade; i++) {
            System.out.println("\n--- Aluno " + (i + 1) + " de " + quantidade + " ---");
            Aluno aluno = cadastrarAluno();
            listaAlunos.add(aluno);
        }

        System.out.println();
        exibirRelatorioIndividual();
        exibirEstatisticasTurma();
        exibirDistribuicaoResultados();
        exibirMelhoresAlunos();

        scanner.close();
    }

    //Le um número do teclado, repetindo até receber entrada válida
    static int lerInteiro() {
        boolean lido = false;
        int valor = 0;
        while (!lido) {
            try {
                valor = Integer.parseInt(scanner.nextLine().trim());
                lido = true;
            } catch (NumberFormatException e) {
                System.out.print("digite um número válido: ");
            }
        }
        return valor;
    }
    static String lerNome() {
        boolean valido = false;
        String nome = "";
        while (!valido) {
            System.out.print("Nome do aluno: ");
            try {
                nome = validarNome(scanner.nextLine().trim());
                valido = true;
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        return nome;
    }
    static double lerNota(String mensagem) {
        boolean valida = false;
        double nota = 0;
        while (!valida) {
            System.out.print(mensagem);
            try {
                double valorDigitado = Double.parseDouble(scanner.nextLine().trim());
                nota = validarNota(valorDigitado);
                valida = true;
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um número válido.");
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        return nota;
    }

    //Validação do nome (no minimo 3 caracteres)
    static String validarNome(String nome) {
        return nome.length() >= 3
                ? nome
                : lancar(new IllegalArgumentException("O nome deve ter pelo menos 3 caracteres"));
    }

    //Validação da nota (estar entre 0 e 100)
    static double validarNota(double nota) {
        return (nota >= 0 && nota <= 100)
                ? nota
                : lancar(new IllegalArgumentException("Nota deve estar entre 0 e 100"));
    }

    //Cadastro do aluno e notas
    static Aluno cadastrarAluno() {
        Aluno aluno = new Aluno();
        aluno.nome     = lerNome();
        aluno.nota1    = lerNota("Nota 1 (0-100): ");
        aluno.nota2    = lerNota("Nota 2 (0-100): ");
        aluno.nota3    = lerNota("Nota 3 (0-100): ");
        aluno.media    = calcularMedia(aluno.nota1, aluno.nota2, aluno.nota3);
        aluno.status = classificar(aluno.media);
        return aluno;
    }

    // Calcula a média das três notas
    static double calcularMedia(double nota1, double nota2, double nota3) {
        return (nota1 + nota2 + nota3) / 3.0;
    }

    // Classifica o aluno com base na média
    static String classificar(double media) {
        return media >= 70 ? "APROVADO" : (media >= 50 ? "RECUPERAÇÃO" : "REPROVADO");
    }

    // relatorio indivudal de cada aluno
    static void exibirRelatorioIndividual() {
        System.out.println("--- RELATÓRIO INDIVIDUAL ---");
        for (int i = 0; i < listaAlunos.size(); i++) {
            Aluno aluno = listaAlunos.get(i);
            System.out.printf("%s | Notas: %.0f, %.0f, %.0f | Média: %.2f | %s%n",
                    aluno.nome,
                    aluno.nota1, aluno.nota2, aluno.nota3,
                    aluno.media,
                    aluno.status);
        }
        System.out.println();
    }

    // Estatistica da turma
    static void exibirEstatisticasTurma() {
        System.out.println("--- ESTATÍSTICAS DA TURMA ---");

        double maiorMedia = listaAlunos.get(0).media;
        double menorMedia = listaAlunos.get(0).media;
        double somaMedias = 0;

        for (int i = 0; i < listaAlunos.size(); i++) {
            double mediaAtual = listaAlunos.get(i).media;

            maiorMedia = mediaAtual > maiorMedia ? mediaAtual : maiorMedia;
            menorMedia = mediaAtual < menorMedia ? mediaAtual : menorMedia;
            somaMedias = somaMedias + mediaAtual;
        }

        double mediaGeral = somaMedias / listaAlunos.size();

        System.out.printf("Maior média: %.2f%n", maiorMedia);
        System.out.printf("Menor média: %.2f%n", menorMedia);
        System.out.printf("Média geral: %.2f%n", mediaGeral);
        System.out.println();
    }

    // contagem de alunos por status
    static void exibirDistribuicaoResultados() {
        System.out.println("--- DISTRIBUIÇÃO DE RESULTADOS ---");

        int aprovados   = 0;
        int recuperacao = 0;
        int reprovados  = 0;

        for (int i = 0; i < listaAlunos.size(); i++) {
            String status = listaAlunos.get(i).status;

            aprovados   = aprovados   + (status.equals("APROVADO")    ? 1 : 0);
            recuperacao = recuperacao + (status.equals("RECUPERAÇÃO") ? 1 : 0);
            reprovados  = reprovados  + (status.equals("REPROVADO")   ? 1 : 0);
        }

        System.out.println("APROVADOS: "    + aprovados);
        System.out.println("RECUPERAÇÃO: "  + recuperacao);
        System.out.println("REPROVADOS: "   + reprovados);
        System.out.println();
    }

    // Melhores alunos da turma
    static void exibirMelhoresAlunos() {
        System.out.println("--- MELHORES ALUNOS ---");

        //procura a maior média da turma
        double maiorMedia = listaAlunos.get(0).media;
        for (int i = 1; i < listaAlunos.size(); i++) {
            double mediaAtual = listaAlunos.get(i).media;
            maiorMedia = mediaAtual > maiorMedia ? mediaAtual : maiorMedia;
        }

        //coletar a maior media
        ArrayList<Aluno> melhoresAlunos = new ArrayList<>();
        for (int i = 0; i < listaAlunos.size(); i++) {
            Aluno aluno = listaAlunos.get(i);
            adicionarSe(melhoresAlunos, aluno, aluno.media == maiorMedia);
        }

        //exibe os melhores alunos
        for (int i = 0; i < melhoresAlunos.size(); i++) {
            Aluno aluno = melhoresAlunos.get(i);
            System.out.printf("%s | Média: %.2f%n", aluno.nome, aluno.media);
        }
        System.out.println();
    }
}

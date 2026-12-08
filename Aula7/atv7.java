import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class atv7 {
    private static final String ARQUIVO = "alunos.txt";
    private static final String SEPARADOR = ";";
    private record Aluno(String nome, String curso, double nota) {}
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            boolean continuar = true;
            while (continuar) {
                exibirMenu();
                String opcao = lerLinha(entrada, "Escolha uma opção: ");

                switch (opcao) {
                    case "1" -> cadastrarAluno(entrada);
                    case "2" -> listarRegistros();
                    case "3" -> exibirMedia();
                    case "0" -> continuar = false;
                    default -> System.out.println("Opção inválida.");
                }
                System.out.println();
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada.");
        }
        System.out.println("Sistema encerrado.");
    }

    private static void exibirMenu() {
        System.out.println("=== CADASTRO DE ALUNOS ===");
        System.out.println("1 - Cadastrar aluno");
        System.out.println("2 - Listar registros");
        System.out.println("3 - Calcular média das notas");
        System.out.println("0 - Sair");
    }
    private static String lerLinha(Scanner entrada, String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine().trim();
    }
    private static void cadastrarAluno(Scanner entrada) {
        String nome = lerCampo(entrada, "Nome do aluno: ");
        String curso = lerCampo(entrada, "Curso: ");
        double nota = lerNota(entrada);

        try {
            gravarRegistro(new Aluno(nome, curso, nota));
            System.out.println("Aluno cadastrado em " + new File(ARQUIVO).getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Erro: não foi possível gravar o cadastro: " + e.getMessage());
        }
    }

    private static String lerCampo(Scanner entrada, String mensagem) {
        while (true) {
            String valor = lerLinha(entrada, mensagem);
            if (valor.isEmpty()) {
                System.out.println("Campo obrigatório.");
            } else if (valor.contains(SEPARADOR)) {
                System.out.println("O texto não pode conter o caractere '" + SEPARADOR + "'.");
            } else {
                return valor;
            }
        }
    }

    private static double lerNota(Scanner entrada) {
        while (true) {
            String texto = lerLinha(entrada, "Nota (0 a 10): ").replace(',', '.');
            try {
                double nota = Double.parseDouble(texto);
                if (nota >= 0 && nota <= 10) {
                    return nota;
                }
                System.out.println("A nota deve estar entre 0 e 10.");
            } catch (NumberFormatException e) {
                System.out.println("Nota inválida. Digite um número, como 7,5.");
            }
        }
    }

    private static void gravarRegistro(Aluno aluno) throws IOException {
        // Modo append: acrescenta ao final do arquivo sem apagar cadastros anteriores.
        try (PrintStream saida = new PrintStream(
                new FileOutputStream(ARQUIVO, true), true, StandardCharsets.UTF_8)) {
            saida.println(aluno.nome() + SEPARADOR + aluno.curso() + SEPARADOR + aluno.nota());
            if (saida.checkError()) {
                throw new IOException("falha ao escrever em " + ARQUIVO);
            }
        }
    }

    private static List<Aluno> lerRegistros() throws IOException {
        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) {
            System.out.println("O arquivo " + ARQUIVO + " não existe. Cadastre um aluno primeiro.");
            return new ArrayList<>();
        }
        if (arquivo.length() == 0) {
            System.out.println("O arquivo " + ARQUIVO + " está vazio.");
            return new ArrayList<>();
        }

        List<Aluno> alunos = new ArrayList<>();

        try (FileInputStream fluxo = new FileInputStream(arquivo);
             InputStreamReader leitorBytes = new InputStreamReader(fluxo, StandardCharsets.UTF_8);
             BufferedReader leitor = new BufferedReader(leitorBytes)) {

            String linha;
            int numeroLinha = 0;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                if (linha.isBlank()) {
                    continue;
                }
                Aluno aluno = interpretarLinha(linha);
                if (aluno == null) {
                    System.out.println("Aviso: linha " + numeroLinha + " ignorada (formato inválido).");
                } else {
                    alunos.add(aluno);
                }
            }
        }

        if (alunos.isEmpty()) {
            System.out.println("O arquivo " + ARQUIVO + " não contém registros válidos.");
        }
        return alunos;
    }

    private static Aluno interpretarLinha(String linha) {
        String[] campos = linha.split(SEPARADOR, -1);
        if (campos.length != 3) {
            return null;
        }
        try {
            return new Aluno(campos[0].trim(), campos[1].trim(), Double.parseDouble(campos[2].trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static void listarRegistros() {
        try {
            List<Aluno> alunos = lerRegistros();
            if (alunos.isEmpty()) {
                return;
            }
            System.out.println("Registros (" + alunos.size() + "):");
            int posicao = 1;
            for (Aluno aluno : alunos) {
                System.out.printf("%d. Nome: %s | Curso: %s | Nota: %.2f%n",
                        posicao++, aluno.nome(), aluno.curso(), aluno.nota());
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }

    private static void exibirMedia() {
        try {
            List<Aluno> alunos = lerRegistros();
            if (alunos.isEmpty()) {
                return;
            }
            double media = calcularMedia(alunos);
            System.out.printf("Média das notas (%d alunos): %.2f%n", alunos.size(), media);
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
    private static double calcularMedia(List<Aluno> alunos) {
        double soma = 0;
        for (Aluno aluno : alunos) {
            soma += aluno.nota();
        }
        return soma / alunos.size();
    }
}
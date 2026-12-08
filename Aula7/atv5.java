import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class atv5 {

    private record Estatisticas(int linhas, long palavras, long caracteres,
                                int numeroLinhaMaior, String linhaMaior) {}

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Caminho do arquivo de texto: ");
        String caminho = entrada.nextLine().trim();

        if (caminho.isEmpty()) {
            System.out.println("Erro: nenhum caminho informado.");
            return;
        }

        File arquivo = new File(caminho);
        if (!arquivo.exists()) {
            System.out.println("Erro: o arquivo não existe: " + caminho);
            return;
        }
        if (!arquivo.isFile()) {
            System.out.println("Erro: o caminho não é um arquivo: " + caminho);
            return;
        }
        try {
            Estatisticas estatisticas = analisar(arquivo);
            exibir(estatisticas);
        } catch (FileNotFoundException e) {
            System.out.println("Erro: não foi possível abrir o arquivo (sem permissão de leitura?): " + caminho);
        } catch (IOException e) {
            System.out.println("Erro durante a leitura do arquivo: " + e.getMessage());
        }
    }

    private static Estatisticas analisar(File arquivo) throws IOException {
        int linhas = 0;
        long palavras = 0;
        long caracteres = 0;
        int tamanhoMaior = -1;
        int numeroLinhaMaior = 0;
        String linhaMaior = "";
        try (BufferedReader leitor = new BufferedReader(
                new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {

            String linha;
            while ((linha = leitor.readLine()) != null) {
                linhas++;
                palavras += contarPalavras(linha);
                caracteres += linha.length();

                if (linha.length() > tamanhoMaior) {
                    tamanhoMaior = linha.length();
                    numeroLinhaMaior = linhas;
                    linhaMaior = linha;
                }
            }
        }

        return new Estatisticas(linhas, palavras, caracteres, numeroLinhaMaior, linhaMaior);
    }
    private static long contarPalavras(String linha) {
        if (linha.isBlank()) {
            return 0;
        }
        return linha.trim().split("\\s+").length;
    }
    private static void exibir(Estatisticas e) {
        System.out.println("Linhas: " + e.linhas());
        System.out.println("Palavras: " + e.palavras());
        System.out.println("Caracteres (sem quebras de linha): " + e.caracteres());
        if (e.numeroLinhaMaior() == 0) {
            System.out.println("Linha com mais caracteres: (arquivo vazio)");
        } else {
            System.out.println("Linha com mais caracteres (nº " + e.numeroLinhaMaior()
                    + ", " + e.linhaMaior().length() + " caracteres): " + e.linhaMaior());
        }
    }
}
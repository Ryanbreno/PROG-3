import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class atv6 {

    private static final Scanner entrada = new Scanner(System.in);
    private static File diretorio;
    public static void main(String[] args) {
        diretorio = solicitarCaminho();

        boolean continuar = true;
        while (continuar) {
            exibirMenu();
            String opcao = lerTexto("Escolha uma opção: ");
            switch (opcao) {
                case "1" -> verificarExistencia();
                case "2" -> criarDiretorio();
                case "3" -> listarConteudo();
                case "4" -> exibirCaminhoETamanho();
                case "5" -> criarArquivoTexto();
                case "0" -> continuar = false;
                default -> System.out.println("Opção inválida.");
            }
            System.out.println();
        }
        System.out.println("Programa encerrado.");
    }

    private static File solicitarCaminho() {
        while (true) {
            String texto = lerTexto("Informe o caminho do diretório: ");
            if (texto.isEmpty()) {
                System.out.println("Caminho vazio. Tente novamente.");
                continue;
            }
            File caminho = new File(texto);
            if (caminho.exists() && !caminho.isDirectory()) {
                System.out.println("O caminho existe, mas não é um diretório. Informe outro.");
                continue;
            }
            return caminho;
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        try {
            return entrada.nextLine().trim();
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada.");
            System.exit(0);
            return "";
        }
    }
    private static void exibirMenu() {
        System.out.println("=== MENU ===");
        System.out.println("Diretório: " + diretorio.getPath());
        System.out.println("1 - Verificar se o diretório existe");
        System.out.println("2 - Criar o diretório (caso não exista)");
        System.out.println("3 - Listar arquivos e subdiretórios");
        System.out.println("4 - Exibir caminho absoluto e tamanho dos arquivos");
        System.out.println("5 - Criar um novo arquivo de texto no diretório");
        System.out.println("0 - Sair");
    }
    private static boolean diretorioValido() {
        if (!diretorio.exists()) {
            System.out.println("Operação não concluída: o diretório não existe. Use a opção 2 para criá-lo.");
            return false;
        }
        if (!diretorio.isDirectory()) {
            System.out.println("Operação não concluída: o caminho não é um diretório válido.");
            return false;
        }
        return true;
    }
    private static File[] listarItens() {
        File[] itens = diretorio.listFiles();
        if (itens == null) {
            System.out.println("Operação não concluída: não foi possível ler o conteúdo do diretório (sem permissão de leitura?).");
            return null;
        }
        Arrays.sort(itens);
        return itens;
    }

    private static void verificarExistencia() {
        if (!diretorio.exists()) {
            System.out.println("O diretório não existe: " + diretorio.getPath());
        } else if (diretorio.isDirectory()) {
            System.out.println("O diretório existe: " + diretorio.getAbsolutePath());
        } else {
            System.out.println("O caminho existe, mas não é um diretório: " + diretorio.getAbsolutePath());
        }
    }

    private static void criarDiretorio() {
        if (diretorio.isDirectory()) {
            System.out.println("O diretório já existe: " + diretorio.getAbsolutePath());
            return;
        }
        if (diretorio.exists()) {
            System.out.println("Operação não concluída: já existe um arquivo com este caminho.");
            return;
        }
        if (diretorio.mkdirs()) {
            System.out.println("Diretório criado: " + diretorio.getAbsolutePath());
        } else {
            System.out.println("Operação não concluída: não foi possível criar o diretório. Verifique o caminho e as permissões.");
        }
    }

    private static void listarConteudo() {
        if (!diretorioValido()) {
            return;
        }
        File[] itens = listarItens();
        if (itens == null) {
            return;
        }
        if (itens.length == 0) {
            System.out.println("O diretório está vazio.");
            return;
        }
        System.out.println("Conteúdo (" + itens.length + " itens):");
        for (File item : itens) {
            String marca = item.isDirectory() ? "[DIR] " : "[ARQ] ";
            System.out.println(marca + item.getName());
        }
    }

    private static void exibirCaminhoETamanho() {
        if (!diretorioValido()) {
            return;
        }
        File[] itens = listarItens();
        if (itens == null) {
            return;
        }
        if (itens.length == 0) {
            System.out.println("O diretório está vazio.");
            return;
        }
        for (File item : itens) {
            if (item.isFile()) {
                System.out.println("[ARQ] " + item.getAbsolutePath() + " - " + item.length() + " bytes");
            } else {
                System.out.println("[DIR] " + item.getAbsolutePath());
            }
        }
    }

    private static void criarArquivoTexto() {
        if (!diretorioValido()) {
            return;
        }
        String nome = lerTexto("Nome do novo arquivo (ex.: notas): ");
        if (nome.isEmpty() || nome.contains("/") || nome.contains("\\")
                || nome.equals(".") || nome.equals("..")) {
            System.out.println("Operação não concluída: nome de arquivo inválido.");
            return;
        }
        if (!nome.toLowerCase().endsWith(".txt")) {
            nome += ".txt";
        }
        File arquivo = new File(diretorio, nome);
        if (arquivo.exists()) {
            System.out.println("Operação não concluída: já existe um item com o nome " + nome + ".");
            return;
        }
        try {
            if (arquivo.createNewFile()) {
                System.out.println("Arquivo criado: " + arquivo.getAbsolutePath());
            } else {
                System.out.println("Operação não concluída: não foi possível criar o arquivo.");
            }
        } catch (IOException e) {
            System.out.println("Operação não concluída: erro ao criar o arquivo: " + e.getMessage());
        }
    }
}
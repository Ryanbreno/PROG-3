import java.io.File;
import java.util.Arrays;
import java.util.Scanner;

public class atv3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Informe um caminho: ");
        String caminho = entrada.nextLine().trim();

        if (caminho.isEmpty()) {
            System.out.println("Nenhum caminho informado.");
            return;
        }

        File recurso = new File(caminho);
        if (!recurso.exists()) {
            System.out.println("O recurso não existe: " + caminho);
            return;
        }
        System.out.println("Caminho absoluto: " + recurso.getAbsolutePath());
        if (recurso.isFile()) {
            System.out.println("Tipo: arquivo");
            System.out.println("Tamanho: " + recurso.length() + " bytes");
        } else if (recurso.isDirectory()) {
            System.out.println("Tipo: diretório");
            listarConteudo(recurso);
        } else {
            System.out.println("Tipo: outro (não é arquivo nem diretório)");
        }
    }

    private static void listarConteudo(File diretorio) {
        File[] itens = diretorio.listFiles();

        if (itens == null) {
            System.out.println("Não foi possível listar o conteúdo (sem permissão de leitura?).");
            return;
        }
        Arrays.sort(itens);
        System.out.println("Conteúdo (" + itens.length + " itens):");
        for (File item : itens) {
            String marca = item.isDirectory() ? "[DIR] " : "[ARQ] ";
            System.out.println(marca + item.getName());
        }
    }
}
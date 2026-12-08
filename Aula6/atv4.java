import java.util.ArrayList;
import java.util.Scanner;

public class atv4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<String> catalogo = new ArrayList<>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n1 - Adicionar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Pesquisar livro");
            System.out.println("4 - Remover livro");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();
            entrada.nextLine();
            if (opcao == 1) {
                System.out.print("Digite o título do livro: ");
                String titulo = entrada.nextLine();
                catalogo.add(titulo);
                System.out.println("Livro adicionado com sucesso.");
            } else if (opcao == 2) {
                if (catalogo.isEmpty()) {
                    System.out.println("Nenhum livro cadastrado.");
                } else {
                    for (int i = 0; i < catalogo.size(); i++) {
                        System.out.println(i + " - " + catalogo.get(i));
                    }
                }
            } else if (opcao == 3) {
                System.out.print("Digite o título para pesquisar: ");
                String titulo = entrada.nextLine();
                if (catalogo.contains(titulo)) {
                    System.out.println("Livro encontrado no catálogo.");
                } else {
                    System.out.println("Livro não encontrado.");
                }
            } else if (opcao == 4) {
                System.out.print("Digite o índice do livro a remover: ");
                int indice = entrada.nextInt();
                entrada.nextLine();
                if (indice >= 0 && indice < catalogo.size()) {
                    String removido = catalogo.remove(indice);
                    System.out.println("Livro removido: " + removido);
                } else {
                    System.out.println("Índice inválido.");
                }
            } else if (opcao == 0) {
                System.out.println("Encerrando o programa.");
            } else {
                System.out.println("Opção inválida.");
            }
        }
        entrada.close();
    }
}
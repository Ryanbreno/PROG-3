import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class atv6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        HashMap<String, Integer> estoque = new HashMap<>();
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n1 - Cadastrar produto");
            System.out.println("2 - Consultar quantidade");
            System.out.println("3 - Atualizar quantidade");
            System.out.println("4 - Remover produto");
            System.out.println("5 - Exibir produtos");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();
            entrada.nextLine();
            if (opcao == 1) {
                System.out.print("Digite o nome do produto: ");
                String produto = entrada.nextLine();
                if (estoque.containsKey(produto)) {
                    System.out.println("Produto já cadastrado. Use a opção de atualizar.");
                } else {
                    System.out.print("Digite a quantidade: ");
                    int quantidade = entrada.nextInt();
                    entrada.nextLine();
                    estoque.put(produto, quantidade);
                    System.out.println("Produto cadastrado com sucesso.");
                }
            } else if (opcao == 2) {
                System.out.print("Digite o nome do produto: ");
                String produto = entrada.nextLine();
                if (estoque.containsKey(produto)) {
                    System.out.println("Quantidade de " + produto + ": " + estoque.get(produto));
                } else {
                    System.out.println("Produto não cadastrado.");
                }
            } else if (opcao == 3) {
                System.out.print("Digite o nome do produto: ");
                String produto = entrada.nextLine();
                if (estoque.containsKey(produto)) {
                    System.out.print("Digite a nova quantidade: ");
                    int quantidade = entrada.nextInt();
                    entrada.nextLine();
                    estoque.put(produto, quantidade);
                    System.out.println("Quantidade atualizada com sucesso.");
                } else {
                    System.out.println("Produto não cadastrado.");
                }
            } else if (opcao == 4) {
                System.out.print("Digite o nome do produto: ");
                String produto = entrada.nextLine();
                if (estoque.containsKey(produto)) {
                    estoque.remove(produto);
                    System.out.println("Produto removido com sucesso.");
                } else {
                    System.out.println("Produto não cadastrado.");
                }
            } else if (opcao == 5) {
                if (estoque.isEmpty()) {
                    System.out.println("Nenhum produto cadastrado.");
                } else {
                    for (Map.Entry<String, Integer> item : estoque.entrySet()) {
                        System.out.println(item.getKey() + ": " + item.getValue() + " unidades");
                    }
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
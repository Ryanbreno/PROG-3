import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<ItemBiblioteca> itens = new ArrayList<>();
        itens.add(new Livro("Clean Code", "L001", "Robert C. Martin"));
        itens.add(new Revista("Superinteressante", "R001", 452));
        itens.add(new MidiaDigital("Matrix", "M001", "Blu-ray"));
        itens.add(new Jornal("Folha de S.Paulo", "J001", LocalDate.now().minusDays(1)));
        itens.add(new Artigo("A formação em Computação e a (falta de) acessibilidade em sistemas computacionais", "A001", "Ryan Breno", "CSBC"));
        itens.add(new Monografia("TCC EXEMPLO", "MG001", "Taina", "UFMT"));

        List<Movimentacao> historico = new ArrayList<>();
        
        boolean continuar = true;
        while (continuar) {
            exibirMenu();
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1":
                    imprimirAcervo(itens);
                    break;

                case "2":
                    realizarEmprestimo(scanner, itens, historico);
                    break;

                case "3":
                    realizarDevolucao(scanner, itens, historico);
                    break;

                case "4":
                    imprimirHistorico(historico);
                    break;

                case "5":
                    continuar = false;
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida. Digite um número de 1 a 4.");
            }
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n===== Sistema de Biblioteca =====");
        System.out.println("1 - Listar itens do acervo");
        System.out.println("2 - Emprestar um item");
        System.out.println("3 - Devolver um item");
        System.out.println("4 - Ver histórico de movimentações (entradas e saídas)");
        System.out.println("5 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void imprimirAcervo(List<ItemBiblioteca> itens) {
        System.out.println("\n===== Acervo =====");
        for (ItemBiblioteca item : itens) {
            System.out.println(item);
        }
    }

    private static void realizarEmprestimo(Scanner scanner, List<ItemBiblioteca> itens, List<Movimentacao> historico) {
        System.out.print("Digite o código do item que deseja emprestar: ");
        String codigo = scanner.nextLine().trim();

        ItemBiblioteca item = buscarPorCodigo(itens, codigo);
        if (item == null) {
            System.out.println("[Erro] Nenhum item encontrado com o código '" + codigo + "'.");
            return;
        }

        int prazoEscolhido = escolherPrazo(scanner);

        try {
            item.emprestar(prazoEscolhido);
            historico.add(new Movimentacao(TipoMovimentacao.EMPRESTIMO, item.getTitulo(), item.getCodigo(), LocalDate.now()));
        } catch (ItemJaEmprestadoException | PrazoInvalidoException e) {
            System.out.println("[Erro tratado] " + e.getMessage());
        }
    }

    private static int escolherPrazo(Scanner scanner) {
        while (true) {
            System.out.println("Escolha o prazo de empréstimo:");
            System.out.println("1 - 15 dias");
            System.out.println("2 - 30 dias");
            System.out.println("3 - 60 dias");
            System.out.print("Opção: ");
            String opcao = scanner.nextLine().trim();
            switch (opcao) {
                case "1":
                    return 15;
                case "2":
                    return 30;
                case "3":
                    return 60;
                default:
                    System.out.println("[Erro] Opção inválida. Escolha 1, 2 ou 3.");
            }
        }
    }

    private static void realizarDevolucao(Scanner scanner, List<ItemBiblioteca> itens, List<Movimentacao> historico) {
        System.out.print("Digite o código do item que deseja devolver: ");
        String codigo = scanner.nextLine().trim();

        ItemBiblioteca item = buscarPorCodigo(itens, codigo);
        if (item == null) {
            System.out.println("[Erro] Nenhum item encontrado com o código '" + codigo + "'.");
            return;
        }

        System.out.print("Digite a data de devolução (dd/MM/yyyy) ou deixe em branco para hoje: ");
        String textoData = scanner.nextLine().trim();

        LocalDate dataDevolucao;
        if (textoData.isEmpty()) {
            dataDevolucao = LocalDate.now();
        } else {
            try {
                dataDevolucao = LocalDate.parse(textoData, FORMATO_DATA);
            } catch (DateTimeParseException e) {
                System.out.println("[Erro] Data inválida. Use o formato dd/MM/yyyy. Operação cancelada.");
                return;
            }
        }

        try {
            item.devolver(dataDevolucao);
            historico.add(new Movimentacao(TipoMovimentacao.DEVOLUCAO, item.getTitulo(), item.getCodigo(), dataDevolucao));
        } catch (ItemNaoEmprestadoException e) {
            System.out.println("[Erro tratado] " + e.getMessage());
        }
    }

    private static void imprimirHistorico(List<Movimentacao> historico) {
        System.out.println("\n===== Histórico de movimentações =====");
        if (historico.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada ainda.");
            return;
        }
        for (Movimentacao mov : historico) {
            System.out.println(mov);
        }
    }

    private static ItemBiblioteca buscarPorCodigo(List<ItemBiblioteca> itens, String codigo) {
        for (ItemBiblioteca item : itens) {
            if (item.getCodigo().equalsIgnoreCase(codigo)) {
                return item;
            }
        }
        return null;
    }
}

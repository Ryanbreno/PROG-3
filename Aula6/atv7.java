import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class atv7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Map<String, List<Double>> notas = new HashMap<>();
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n1 - Cadastrar aluno ou adicionar notas");
            System.out.println("2 - Consultar média de um aluno");
            System.out.println("3 - Listar alunos e médias");
            System.out.println("4 - Remover aluno");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            if (opcao == 1) {
                System.out.print("Digite o nome do aluno: ");
                String aluno = entrada.nextLine();
                if (!notas.containsKey(aluno)) {
                    notas.put(aluno, new ArrayList<>());
                    System.out.println("Aluno cadastrado.");
                }
                List<Double> listaNotas = notas.get(aluno);
                System.out.print("Digite uma nota (-1 para encerrar): ");
                double nota = entrada.nextDouble();
                entrada.nextLine();
                while (nota != -1) {
                    listaNotas.add(nota);
                    System.out.print("Digite uma nota (-1 para encerrar): ");
                    nota = entrada.nextDouble();
                    entrada.nextLine();
                }
                System.out.println("Notas registradas para " + aluno + ".");
            } else if (opcao == 2) {
                System.out.print("Digite o nome do aluno: ");
                String aluno = entrada.nextLine();
                if (notas.containsKey(aluno)) {
                    List<Double> listaNotas = notas.get(aluno);
                    System.out.printf("Notas: %s | Média: %.2f%n", listaNotas, calcularMedia(listaNotas));
                } else {
                    System.out.println("Aluno não encontrado.");
                }
            } else if (opcao == 3) {
                exibirAlunos(notas);
            } else if (opcao == 4) {
                System.out.print("Digite o nome do aluno: ");
                String aluno = entrada.nextLine();
                if (notas.containsKey(aluno)) {
                    notas.remove(aluno);
                    System.out.println("Aluno removido.");
                    exibirAlunos(notas);
                } else {
                    System.out.println("Aluno não encontrado.");
                }
            } else if (opcao == 0) {
                System.out.println("Encerrando o programa.");
            } else {
                System.out.println("Opção inválida.");
            }
        }

        entrada.close();
    }

    static double calcularMedia(List<Double> listaNotas) {
        if (listaNotas.isEmpty()) {
            return 0;
        }
        double soma = 0;
        for (double nota : listaNotas) {
            soma += nota;
        }
        return soma / listaNotas.size();
    }
    static void exibirAlunos(Map<String, List<Double>> notas) {
        if (notas.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        for (Map.Entry<String, List<Double>> item : notas.entrySet()) {
            System.out.printf("%s - Notas: %s | Média: %.2f%n",
                    item.getKey(), item.getValue(), calcularMedia(item.getValue()));
        }
    }
}
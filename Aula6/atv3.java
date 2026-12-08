package Aula6;
import java.util.HashMap;
import java.util.Scanner;

public class atv3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        HashMap<String, Integer> pessoas = new HashMap<>();

        for (int i = 1; i <= 5; i++) {
            System.out.print("Digite o nome da pessoa " + i + ": ");
            String nome = entrada.next();
            System.out.print("Digite a idade de " + nome + ": ");
            int idade = entrada.nextInt();
            pessoas.put(nome, idade);
        }
        System.out.print("\nDigite um nome para consulta: ");
        String nomeConsulta = entrada.next();
        if (pessoas.containsKey(nomeConsulta)) {
            System.out.println("Idade de " + nomeConsulta + ": " + pessoas.get(nomeConsulta));
        } else {
            System.out.println(nomeConsulta + " não está cadastrado.");
        }
        System.out.print("\nDigite um nome para remover: ");
        String nomeRemover = entrada.next();
        pessoas.remove(nomeRemover);
        System.out.println("Mapa atualizado: " + pessoas);
        entrada.close();
    }
}
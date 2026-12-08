import java.util.HashSet;
import java.util.Scanner;

public class atv5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        HashSet<String> participantes = new HashSet<>();
        System.out.println("Digite os nomes dos participantes (digite 'fim' para encerrar):");
        String nome = entrada.nextLine();
        while (!nome.equals("fim")) {
            if (participantes.add(nome)) {
                System.out.println("Participante cadastrado.");
            } else {
                System.out.println("Este nome já estava cadastrado. Não foi duplicado.");
            }
            nome = entrada.nextLine();
        }
        System.out.println("\nParticipantes únicos:");
        for (String participante : participantes) {
            System.out.println(participante);
        }

        System.out.println("Total de participantes distintos: " + participantes.size());
        System.out.print("\nDigite um nome para verificar: ");
        String nomeVerificado = entrada.nextLine();
        if (participantes.contains(nomeVerificado)) {
            System.out.println(nomeVerificado + " está inscrito.");
        } else {
            System.out.println(nomeVerificado + " não está inscrito.");
        }
        entrada.close();
    }
}
import java.util.HashSet;
import java.util.Scanner;

public class atv2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        HashSet<String> palavras = new HashSet<>();

        System.out.println("Digite palavras (digite 'fim' para encerrar):");
        String palavra = entrada.next();
        while (!palavra.equals("fim")) {
            palavras.add(palavra);
            palavra = entrada.next();
        }
        System.out.println("\nPalavras únicas:");
        for (String item : palavras) {
            System.out.println(item);
        }
        if (palavras.contains("Java")) {
            System.out.println("A palavra \"Java\" foi digitada.");
        } else {
            System.out.println("A palavra \"Java\" não foi digitada.");
        }
        System.out.println("Quantidade de palavras distintas: " + palavras.size());
        entrada.close();
    }
}
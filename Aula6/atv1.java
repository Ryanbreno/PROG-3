package Aula6;
import java.util.ArrayList;
import java.util.Scanner;

public class atv1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros.add(entrada.nextInt());
        }

        System.out.println("\nNúmeros cadastrados: " + numeros);

        int soma = 0;
        for (int numero : numeros) {
            soma += numero;
        }
        double media = (double) soma / numeros.size();

        System.out.println("Soma: " + soma);
        System.out.printf("Média: %.2f%n", media);

        numeros.removeIf(numero -> numero % 2 == 0);

        System.out.println("Lista sem os números pares: " + numeros);

        entrada.close();
    }
}
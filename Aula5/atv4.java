import java.util.Scanner;

public class atv4 {
    public static void main(String[] args) {
        String[] nomes = {"Ryan", "Gustavo", "Paulo", "Diego", "Elias"};
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite um indice (de 0 a " + (nomes.length - 1) + "): ");
        int indice = entrada.nextInt();

        try {
            System.out.println("Nome na posicao " + indice + ": " + nomes[indice]);
        } catch (ArrayIndexOutOfBoundsException erro) {
            System.out.println("Ops! O indice " + indice + " nao existe. Use um valor entre 0 e " + (nomes.length - 1) + ".");
        }

        entrada.close();
    }
}


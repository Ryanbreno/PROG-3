import java.util.Scanner;

public class atv2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        try {
            System.out.print("Digite um numero inteiro: ");
            String textoDigitado = entrada.nextLine();

            int numero = Integer.parseInt(textoDigitado);
            System.out.println("Voce digitou o inteiro: " + numero);
        } catch (NumberFormatException erro) {
            System.out.println("Isso nao e um numero inteiro valido. Digite apenas numeros inteiros, sem letras ou decimais.");
        } finally {
            System.out.println("Encerrando programa...");
            entrada.close();
        }
    }
}
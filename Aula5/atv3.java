import java.util.Scanner;

public class atv3 {

    public static double calcularRaiz(int numero) throws IllegalArgumentException {
        if (numero < 0) {
            throw new IllegalArgumentException("Nao existe raiz quadrada real de um numero negativo: " + numero);
        }
        return Math.sqrt(numero);
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um numero inteiro: ");
        int numero = entrada.nextInt();

        try {
            double raiz = calcularRaiz(numero);
            System.out.println("Raiz quadrada de " + numero + " = " + raiz);
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }

        entrada.close();
    }
}
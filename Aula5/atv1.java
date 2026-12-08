import java.util.Scanner;


public class atv1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro numero (dividendo): ");
        int primeiroNumero = entrada.nextInt();

        System.out.print("Digite o segundo numero (divisor): ");
        int segundoNumero = entrada.nextInt();

        try {
            int resultado = primeiroNumero / segundoNumero;
            System.out.println("Resultado: " + primeiroNumero + " / " + segundoNumero + " = " + resultado);
        } catch (ArithmeticException erro) {
            System.out.println("Ops! Nao e possivel dividir por zero. Informe um divisor diferente de zero.");
        }

        entrada.close();
    }
}


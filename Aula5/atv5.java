import java.util.Scanner;

public class atv5 {

    // DIFERENÇA ENTRE throw E throws:
    // - throw  (no corpo do método) LANÇA uma exceção de fato, naquele ponto do código.
    // - throws (na assinatura do método) apenas DECLARA que o método pode lançar essa exceção,
    //   avisando quem o chama de que ele precisa tratá-la ou repassá-la.
    public static void validarIdade(int idade) {
        if (idade < 0) {            throw new IllegalArgumentException("A idade nao pode ser negativa: " + idade);
        }
        System.out.println("Idade " + idade + " e valida.");
    }

    // Método intermediário: invoca validarIdade e trata a exceção com try-catch.
    public static void verificarIdade(int idade) {
        try {
            validarIdade(idade);
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = entrada.nextInt();

        verificarIdade(idade);

        entrada.close();
    }
}
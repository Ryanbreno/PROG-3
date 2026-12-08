import java.util.Scanner;

public class atv7 {

    // throw LANÇA o erro no ponto em que a regra é violada.
    // throws, na assinatura, AVISA quem chama que o método pode lançar essa exceção.
    public static void validarIdade(int idade) throws IllegalArgumentException {
        if (idade < 0) {
            throw new IllegalArgumentException("a idade nao pode ser negativa.");
        }
    }

    public static void validarNota(double nota) throws IllegalArgumentException {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("a nota deve estar entre 0 e 10.");
        }
    }

    public static int converterIdade(String texto) throws IllegalArgumentException {
        int idade;
        try {
            idade = Integer.parseInt(texto);
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("a idade deve ser um numero inteiro.");
        }
        validarIdade(idade);
        return idade;
    }

    public static double converterNota(String texto) throws IllegalArgumentException {
        double nota;
        try {
            nota = Double.parseDouble(texto);
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("a nota deve ser um numero.");
        }
        validarNota(nota);
        return nota;
    }

    public static void cadastrarAluno(Scanner entrada) throws IllegalArgumentException {
        System.out.print("Nome: ");
        String nome = entrada.nextLine();

        System.out.print("Idade: ");
        String textoIdade = entrada.nextLine();

        System.out.print("Nota: ");
        String textoNota = entrada.nextLine();

        int idade = converterIdade(textoIdade);
        double nota = converterNota(textoNota);

        System.out.println("Cadastro aceito: " + nome + " (idade " + idade + ", nota " + nota + ")");
    }
        public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int aceitos = 0;
        int rejeitados = 0;
        String resposta;

        try {
            do {
                try {
                    cadastrarAluno(entrada);
                    aceitos++;
                } catch (IllegalArgumentException erro) {
                    System.out.println("Cadastro rejeitado: " + erro.getMessage());
                    rejeitados++;
                }

                System.out.print("Deseja cadastrar outro aluno? (s/n): ");
                resposta = entrada.nextLine();
            } while (resposta.equalsIgnoreCase("s"));
        } finally {
            System.out.println("\nResumo: " + aceitos + " aceito(s) e " + rejeitados + " rejeitado(s).");
            System.out.println("Encerrando programa...");
            entrada.close();
        }
    }
}
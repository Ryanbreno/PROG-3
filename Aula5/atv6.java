import java.util.Scanner;

public class atv6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        try {
            System.out.print("Digite a descricao do produto: ");
            String descricao = entrada.nextLine();

            System.out.print("Digite o preco: ");
            double preco = Double.parseDouble(entrada.nextLine());

            System.out.print("Digite a quantidade: ");
            int quantidade = Integer.parseInt(entrada.nextLine());

            if (preco < 0 || quantidade < 0) {
                throw new IllegalArgumentException("preco e quantidade nao podem ser negativos.");
            }

            System.out.println("Produto: " + descricao + " | Valor total do estoque: R$ " + (preco * quantidade));
        } catch (NumberFormatException erro) {
            System.out.println("Erro: preco ou quantidade nao sao numeros validos.");
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro: " + erro.getMessage());
        } finally {
            System.out.println("Encerrando programa...");
            entrada.close();
        }
    }
}
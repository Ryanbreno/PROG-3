import java.io.IOException;
import java.io.PrintStream;
import java.util.Scanner;
public class atv2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite as anotações (digite FIM para encerrar):");

        try (PrintStream gravador = new PrintStream("anotacoes.txt", "UTF-8")) {
            String linha = entrada.nextLine();
            while (!linha.equals("FIM")) {
                gravador.println(linha);
                linha = entrada.nextLine();
            }
            if (gravador.checkError()) {
                System.out.println("Ocorreu um problema durante a gravação.");
            } else {
                System.out.println("Gravação concluída com sucesso.");
            }
        } catch (IOException e) {
            System.out.println("Não foi possível criar ou gravar o arquivo: " + e.getMessage());
        }
        entrada.close();
    }
}
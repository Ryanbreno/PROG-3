import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class atv1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite o caminho do arquivo de texto: ");
        String caminho = entrada.nextLine();
        try (FileInputStream arquivo = new FileInputStream(caminho);
             InputStreamReader leitor = new InputStreamReader(arquivo, StandardCharsets.UTF_8);
             BufferedReader leitorBuffer = new BufferedReader(leitor)) {

            String linha;
            while ((linha = leitorBuffer.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            System.out.println("Não foi possível abrir ou ler o arquivo: " + e.getMessage());
        }
        entrada.close();
    }
}
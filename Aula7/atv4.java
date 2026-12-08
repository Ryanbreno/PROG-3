import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class atv4 {

    private static final int TAMANHO_BUFFER = 8192;

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Caminho do arquivo de origem: ");
        String caminhoOrigem = entrada.nextLine().trim();
        System.out.print("Caminho do arquivo de destino: ");
        String caminhoDestino = entrada.nextLine().trim();
        if (caminhoOrigem.isEmpty() || caminhoDestino.isEmpty()) {
            System.out.println("Erro: os caminhos de origem e destino são obrigatórios.");
            return;
        }

        File origem = new File(caminhoOrigem);
        File destino = new File(caminhoDestino);
        if (!origem.exists()) {
            System.out.println("Erro: o arquivo de origem não existe: " + caminhoOrigem);
            return;
        }
        if (!origem.isFile()) {
            System.out.println("Erro: a origem não é um arquivo: " + caminhoOrigem);
            return;
        }
        if (origem.getAbsoluteFile().equals(destino.getAbsoluteFile())) {
            System.out.println("Erro: origem e destino são o mesmo arquivo.");
            return;
        }

        System.out.println("Copiando...");
        try {
            long bytesCopiados = copiar(origem, destino);
            System.out.println("Cópia concluída: " + bytesCopiados + " bytes copiados para " + destino.getAbsolutePath());
        } catch (FileNotFoundException e) {
            System.out.println("Erro: não foi possível abrir o arquivo de destino. Verifique se o diretório existe e se há permissão de escrita.");
        } catch (IOException e) {
            System.out.println("Erro durante a cópia: " + e.getMessage());
        }
    }

    private static long copiar(File origem, File destino) throws IOException {
        long total = 0;
        try (FileInputStream entrada = new FileInputStream(origem);
             FileOutputStream saida = new FileOutputStream(destino)) {
            byte[] buffer = new byte[TAMANHO_BUFFER];
            int lidos;
            while (true) {
                try {
                    lidos = entrada.read(buffer);
                } catch (IOException e) {
                    throw new IOException("falha de leitura em '" + origem.getPath() + "': " + e.getMessage(), e);
                }
                if (lidos == -1) {
                    break;
                }
                try {
                    saida.write(buffer, 0, lidos);
                } catch (IOException e) {
                    throw new IOException("falha de escrita em '" + destino.getPath() + "': " + e.getMessage(), e);
                }
                total += lidos;
            }
        }
        return total;
    }
}
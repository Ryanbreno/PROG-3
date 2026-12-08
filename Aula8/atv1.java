import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.*;

public class atv1 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela().setVisible(true));
    }

    static JFrame criarJanela() {
        JFrame janela = new JFrame("Sistema da Biblioteca - Boas-vindas");
        janela.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JLabel rotulo = new JLabel("Bem-vindo(a)!", SwingConstants.CENTER);
        rotulo.setFont(rotulo.getFont().deriveFont(Font.BOLD, 20f));

        JButton botaoFechar = new JButton("Fechar");
        botaoFechar.addActionListener(e -> janela.dispose());

        JPanel rodape = new JPanel();
        rodape.add(botaoFechar);

        janela.setLayout(new BorderLayout(10, 10));
        janela.add(rotulo, BorderLayout.CENTER);
        janela.add(rodape, BorderLayout.SOUTH);
        janela.setSize(360, 160);
        janela.setLocationRelativeTo(null);
        return janela;
    }
}
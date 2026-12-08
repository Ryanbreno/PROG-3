import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.*;

public class atv4 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela().setVisible(true));
    }

    static JFrame criarJanela() {
        JFrame janela = new JFrame("Contador");
        janela.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        Contador contador = new Contador();
        JLabel rotulo = new JLabel("", SwingConstants.CENTER);
        rotulo.setFont(rotulo.getFont().deriveFont(Font.BOLD, 24f));
        JButton maisUm = new JButton("+1");
        JButton menosUm = new JButton("-1");
        JButton zerar = new JButton("Zerar");
        Runnable atualizar = () -> {
            rotulo.setText("Valor: " + contador.getValor());
            menosUm.setEnabled(contador.getValor() > 0);
        };
        maisUm.addActionListener(e -> {
            contador.incrementar();
            atualizar.run();
        });
        menosUm.addActionListener(e -> {
            contador.decrementar();
            atualizar.run();
        });
        zerar.addActionListener(e -> {
            contador.zerar();
            atualizar.run();
        });

        JPanel botoes = new JPanel();
        botoes.add(menosUm);
        botoes.add(maisUm);
        botoes.add(zerar);
        janela.setLayout(new BorderLayout(10, 10));
        janela.add(rotulo, BorderLayout.CENTER);
        janela.add(botoes, BorderLayout.SOUTH);
        atualizar.run();
        janela.setSize(320, 170);
        janela.setLocationRelativeTo(null);
        return janela;
    }

    static final class Contador {
        private int valor;
        int getValor() { return valor; }
        void incrementar() { valor++; }
        void decrementar() {
            if (valor > 0) {
                valor--;
            }
        }
        void zerar() { valor = 0; }
    }
}
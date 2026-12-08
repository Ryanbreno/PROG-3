import java.awt.BorderLayout;
import javax.swing.*;

public class atv7 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela().setVisible(true));
    }

    static JFrame criarJanela() {
        JFrame janela = new JFrame("Menu de aplicação");
        janela.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        JTextField itemEscolhido = new JTextField(30);
        itemEscolhido.setEditable(false);
        JMenuBar barra = new JMenuBar();
        JMenu menuArquivo = new JMenu("Arquivo");
        JMenuItem itemNovo = new JMenuItem("Novo");
        JMenu submenuAbrir = new JMenu("Abrir");
        JMenuItem itemAbrirLocal = new JMenuItem("Arquivo local");
        JMenuItem itemAbrirRede = new JMenuItem("Arquivo de rede");
        submenuAbrir.add(itemAbrirLocal);
        submenuAbrir.add(itemAbrirRede);
        JMenuItem itemSair = new JMenuItem("Sair");
        menuArquivo.add(itemNovo);
        menuArquivo.add(submenuAbrir);
        menuArquivo.addSeparator();
        menuArquivo.add(itemSair);

        JMenu menuAjuda = new JMenu("Ajuda");
        JMenuItem itemSobre = new JMenuItem("Sobre");
        menuAjuda.add(itemSobre);

        barra.add(menuArquivo);
        barra.add(menuAjuda);
        janela.setJMenuBar(barra);

        itemNovo.addActionListener(e -> mostrar(itemEscolhido, "Novo"));
        itemAbrirLocal.addActionListener(e -> mostrar(itemEscolhido, "Abrir > Arquivo local"));
        itemAbrirRede.addActionListener(e -> mostrar(itemEscolhido, "Abrir > Arquivo de rede"));
        itemSobre.addActionListener(e -> mostrar(itemEscolhido, "Sobre"));
        itemSair.addActionListener(e -> confirmarSaida(janela));

        JPanel base = new JPanel(new BorderLayout());
        base.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        base.add(new JLabel("Item escolhido:"), BorderLayout.NORTH);
        base.add(itemEscolhido, BorderLayout.CENTER);
        janela.setContentPane(base);

        janela.pack();
        janela.setLocationRelativeTo(null);
        return janela;
    }

    static void mostrar(JTextField campo, String item) {
        campo.setText(item);
    }
    static void confirmarSaida(JFrame janela) {
        int resposta = JOptionPane.showConfirmDialog(janela, "Deseja realmente sair?",
                "Confirmar saída", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION) {
            janela.dispose();
            System.exit(0);
        }
    }
}
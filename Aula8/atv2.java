import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.*;

public class atv2 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela().setVisible(true));
    }

    static JFrame criarJanela() {
        JFrame janela = new JFrame("Login");
        janela.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        JTextField campoUsuario = new JTextField(15);
        JPasswordField campoSenha = new JPasswordField(15);
        JButton botaoEntrar = new JButton("Entrar");
        JPanel formulario = new JPanel(new GridLayout(3, 2, 8, 8));
        formulario.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        formulario.add(new JLabel("Usuário:"));
        formulario.add(campoUsuario);
        formulario.add(new JLabel("Senha:"));
        formulario.add(campoSenha);
        formulario.add(new JLabel());
        formulario.add(botaoEntrar);
        botaoEntrar.addActionListener(e -> entrar(janela, campoUsuario));
        janela.add(formulario);
        janela.pack();
        janela.setLocationRelativeTo(null);
        return janela;
    }

    static void entrar(Component janela, JTextField campoUsuario) {
        String usuario = campoUsuario.getText().trim();
        if (usuario.isEmpty()) {
            JOptionPane.showMessageDialog(janela, "Digite o nome de usuário.",
                    "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(janela, "Bem-vindo(a), " + usuario + "!",
                "Boas-vindas", JOptionPane.INFORMATION_MESSAGE);
    }
}
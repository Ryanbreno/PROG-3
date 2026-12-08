import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.math.RoundingMode;
import javax.swing.*;

public class atv3 {

    private static final String[] OPERACOES = {"somar", "subtrair", "multiplicar", "dividir"};

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela().setVisible(true));
    }

    static JFrame criarJanela() {
        JFrame janela = new JFrame("Calculadora");
        janela.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JTextField campoA = new JTextField(10);
        JTextField campoB = new JTextField(10);
        JComboBox<String> comboOperacao = new JComboBox<>(OPERACOES);
        JCheckBox mostrarEmDialogo = new JCheckBox("Mostrar resultado em JOptionPane");
        JButton botaoCalcular = new JButton("Calcular");
        JLabel resultado = new JLabel(" ");

        JPanel painel = new JPanel(new GridLayout(0, 2, 8, 8));
        painel.add(new JLabel("Primeiro número:"));
        painel.add(campoA);
        painel.add(new JLabel("Segundo número:"));
        painel.add(campoB);
        painel.add(new JLabel("Operação:"));
        painel.add(comboOperacao);
        painel.add(mostrarEmDialogo);
        painel.add(botaoCalcular);

        JPanel base = new JPanel(new BorderLayout(10, 10));
        base.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        base.add(painel, BorderLayout.CENTER);
        base.add(resultado, BorderLayout.SOUTH);
        janela.setContentPane(base);

        botaoCalcular.addActionListener(e -> {
            try {
                double a = lerNumero(campoA.getText());
                double b = lerNumero(campoB.getText());
                String textoResultado = formatar(calcular(a, b, (String) comboOperacao.getSelectedItem()));

                if (mostrarEmDialogo.isSelected()) {
                    JOptionPane.showMessageDialog(janela, "Resultado: " + textoResultado,
                            "Resultado", JOptionPane.INFORMATION_MESSAGE);
                    resultado.setText(" ");
                } else {
                    resultado.setText("Resultado: " + textoResultado);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(janela, "Informe números válidos (ex.: 7,5).",
                        "Entrada inválida", JOptionPane.ERROR_MESSAGE);
            } catch (ArithmeticException ex) {
                JOptionPane.showMessageDialog(janela, ex.getMessage(),
                        "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        janela.pack();
        janela.setLocationRelativeTo(null);
        return janela;
    }

    static double calcular(double a, double b, String operacao) {
        return switch (operacao) {
            case "somar" -> a + b;
            case "subtrair" -> a - b;
            case "multiplicar" -> a * b;
            case "dividir" -> {
                if (b == 0) {
                    throw new ArithmeticException("Divisão por zero não é permitida.");
                }
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Operação desconhecida: " + operacao);
        };
    }

    static double lerNumero(String texto) {
        double valor = Double.parseDouble(texto.trim().replace(',', '.'));
        if (!Double.isFinite(valor)) {
            throw new NumberFormatException("Valor não finito: " + texto);
        }
        return valor;
    }

    static String formatar(double valor) {
        return BigDecimal.valueOf(valor)
                .setScale(6, RoundingMode.HALF_UP)
                .stripTrailingZeros()
                .toPlainString();
    }
}
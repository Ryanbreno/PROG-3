import java.time.LocalDate;

public class Movimentacao {
    private TipoMovimentacao tipo;
    private String tituloItem;
    private String codigoItem;
    private LocalDate data;

    public Movimentacao(TipoMovimentacao tipo, String tituloItem, String codigoItem, LocalDate data) {
        this.tipo = tipo;
        this.tituloItem = tituloItem;
        this.codigoItem = codigoItem;
        this.data = data;
    }

    @Override
    public String toString() {
        String acao = (tipo == TipoMovimentacao.EMPRESTIMO) ? "SAÍDA (empréstimo)" : "ENTRADA (devolução)";
        return String.format("[%s] %-20s | %-25s | código: %s", data, acao, tituloItem, codigoItem);
    }
}

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class ItemBiblioteca {
    protected static final int[] PRAZOS_PERMITIDOS = {15, 30, 60};
    protected String titulo;
    protected String codigo;
    protected boolean disponivel;
    protected LocalDate dataEmprestimo;
    protected int prazoDias;
    protected double multaAcumulada;

    public ItemBiblioteca(String titulo, String codigo) {
        this.titulo = titulo;
        this.codigo = codigo;
        this.disponivel = true;
        this.dataEmprestimo = null;
        this.prazoDias = 0;
        this.multaAcumulada = 0.0;
    }

    public abstract void emprestar(int prazoDiasEscolhido) throws ItemJaEmprestadoException, PrazoInvalidoException;
    public abstract void devolver(LocalDate dataDevolucao) throws ItemNaoEmprestadoException;
    public abstract void multar(long diasAtraso);

    protected void emprestarPadrao(int prazoDiasEscolhido) throws ItemJaEmprestadoException, PrazoInvalidoException {
        if (!disponivel) {
            throw new ItemJaEmprestadoException(
                    "[" + titulo + "] já está emprestado. Não é possível emprestar novamente.");
        }

        boolean prazoValido = false;
        for (int prazoPermitido : PRAZOS_PERMITIDOS) {
            if (prazoPermitido == prazoDiasEscolhido) {
                prazoValido = true;
                break;
            }
        }
        if (!prazoValido) {
            throw new PrazoInvalidoException(
                    "Prazo de " + prazoDiasEscolhido + " dias inválido. Prazos permitidos: 15, 30 ou 60 dias.");
        }

        disponivel = false;
        dataEmprestimo = LocalDate.now();
        prazoDias = prazoDiasEscolhido;
        System.out.println("[" + titulo + "] emprestado em " + dataEmprestimo
                + " com prazo de " + prazoDias + " dias.");
    }

    protected void devolverPadrao(LocalDate dataDevolucao) throws ItemNaoEmprestadoException {
        if (disponivel) {
            throw new ItemNaoEmprestadoException("[" + titulo + "] não estava emprestado.");
        }
        LocalDate dataLimite = dataEmprestimo.plusDays(prazoDias);
        long diasAtraso = ChronoUnit.DAYS.between(dataLimite, dataDevolucao);

        System.out.println("[" + titulo + "] devolvido em " + dataDevolucao
                + " (prazo era " + dataLimite + ", " + prazoDias + " dias).");

        if (diasAtraso > 0) {
            multar(diasAtraso);
        } else {
            System.out.println("[" + titulo + "] devolvido dentro do prazo. Sem multa.");
        }

        disponivel = true;
        dataEmprestimo = null;
        prazoDias = 0;
    }

    protected void multarPadrao(long diasAtraso, double taxaPorDia) {
        double valor = diasAtraso * taxaPorDia;
        multaAcumulada += valor;
        System.out.printf("[%s] Multa aplicada: %d dia(s) de atraso x R$%.2f = R$%.2f (total acumulado: R$%.2f)%n",
                titulo, diasAtraso, taxaPorDia, valor, multaAcumulada);
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public double getMultaAcumulada() {
        return multaAcumulada;
    }

    @Override
    public String toString() {
        String situacao = disponivel ? "disponível" : ("emprestado (prazo " + prazoDias + " dias)");
        return String.format("%-12s | %-25s | código: %-6s | %s | multa: R$%.2f",
                getClass().getSimpleName(), titulo, codigo,
                situacao,
                multaAcumulada);
    }
}

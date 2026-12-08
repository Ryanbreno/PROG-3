import java.time.LocalDate;

public class Jornal extends ItemBiblioteca {
    private static final double TAXA_MULTA_DIA = 0.20;
    private LocalDate dataPublicacao;

    public Jornal(String titulo, String codigo, LocalDate dataPublicacao) {
        super(titulo, codigo);
        this.dataPublicacao = dataPublicacao;
    }

    @Override
    public void emprestar(int prazoDiasEscolhido) throws ItemJaEmprestadoException, PrazoInvalidoException {
        emprestarPadrao(prazoDiasEscolhido);
    }

    @Override
    public void devolver(LocalDate dataDevolucao) throws ItemNaoEmprestadoException {
        devolverPadrao(dataDevolucao);
    }

    @Override
    public void multar(long diasAtraso) {
        multarPadrao(diasAtraso, TAXA_MULTA_DIA);
    }

    public LocalDate getDataPublicacao() {
        return dataPublicacao;
    }
}

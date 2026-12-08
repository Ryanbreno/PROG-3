import java.time.LocalDate;

public class Revista extends ItemBiblioteca {
    private static final double TAXA_MULTA_DIA = 0.30;
    private int edicao;

    public Revista(String titulo, String codigo, int edicao) {
        super(titulo, codigo);
        this.edicao = edicao;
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

    public int getEdicao() {
        return edicao;
    }
}

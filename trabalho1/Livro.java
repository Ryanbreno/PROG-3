import java.time.LocalDate;

public class Livro extends ItemBiblioteca {
    private static final double TAXA_MULTA_DIA = 0.50;
    private String autor;

    public Livro(String titulo, String codigo, String autor) {
        super(titulo, codigo);
        this.autor = autor;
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

    public String getAutor() {
        return autor;
    }
}

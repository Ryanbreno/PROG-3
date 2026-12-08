import java.time.LocalDate;

public class Monografia extends ItemBiblioteca {
    private static final double TAXA_MULTA_DIA = 0.40;
    private String autor;
    private String revistaCientifica;

    public Monografia(String titulo, String codigo, String autor, String revistaCientifica) {
        super(titulo, codigo);
        this.autor = autor;
        this.revistaCientifica = revistaCientifica;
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

    public String getRevistaCientifica() {
        return revistaCientifica;
    }
}

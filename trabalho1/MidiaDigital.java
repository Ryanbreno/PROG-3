import java.time.LocalDate;

public class MidiaDigital extends ItemBiblioteca {
    private static final double TAXA_MULTA_DIA = 1.00;
    private String formato;

    public MidiaDigital(String titulo, String codigo, String formato) {
        super(titulo, codigo);
        this.formato = formato;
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

    public String getFormato() {
        return formato;
    }
}


enum NivelAcesso {
    BASICO,
    INTERMEDIARIO,
    ADMIN
}

class Usuario {
    private String nome;
    private NivelAcesso nivelAcesso;

    public Usuario(String nome, NivelAcesso nivelAcesso) {
        this.nome = nome;
        this.nivelAcesso = nivelAcesso;
    }
    public String getNome() {
        return nome;
    }
    public NivelAcesso getNivelAcesso() {
        return nivelAcesso;
    }

    public boolean verificarPermissao(String recurso) {
        if (recurso == null) return false;
        String recursoUpper = recurso.toUpperCase();

        switch (nivelAcesso) {
            case BASICO:
                return recursoUpper.equals("CONSULTAR");
            case INTERMEDIARIO:
                return recursoUpper.equals("CONSULTAR") || recursoUpper.equals("EDITAR");
            case ADMIN:
                return recursoUpper.equals("CONSULTAR") || recursoUpper.equals("EDITAR") || recursoUpper.equals("GERENCIAR_USUARIOS");
            default:
                return false;
        }
    }

    public void testarAcesso(String recurso) {
        boolean permitido = verificarPermissao(recurso);
        System.out.println("Usuário: " + nome + " (" + nivelAcesso + ") -> Recurso '" + recurso + "': " + (permitido ? "PERMITIDO" : "NEGADO"));
    }
}

public class atv6 {
    public static void main(String[] args) {
        Usuario usuarioBasico = new Usuario("Junior", NivelAcesso.BASICO);
        Usuario usuarioIntermediario = new Usuario("Paulo", NivelAcesso.INTERMEDIARIO);
        Usuario usuarioAdmin = new Usuario("Ryan", NivelAcesso.ADMIN);
        String[] recursos = {"CONSULTAR", "EDITAR", "GERENCIAR_USUARIOS"};
        System.out.println("=== TESTANDO PERMISSÕES DE ACESSO ===\n");
        for (String recurso : recursos) {
            usuarioBasico.testarAcesso(recurso);
        }
        System.out.println("\n-----------------------------------\n");
        for (String recurso : recursos) {
            usuarioIntermediario.testarAcesso(recurso);
        }
        System.out.println("\n-----------------------------------\n");
        for (String recurso : recursos) {
            usuarioAdmin.testarAcesso(recurso);
        }
    }
}
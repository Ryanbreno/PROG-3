interface Corredor {
    void correr();
}

interface Nadador {
    void nadar();
}
interface Ciclista {
    void pedalar();
}
class Triatleta implements Corredor, Nadador, Ciclista {
    private String nome;

    public Triatleta(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public void correr() {
        System.out.println(nome + " está correndo na pista.");
    }
    @Override
    public void nadar() {
        System.out.println(nome + " está nadando no mar.");
    }
    @Override
    public void pedalar() {
        System.out.println(nome + " está pedalando na estrada.");
    }

    public void mostrarModalidades() {
        System.out.println("=== Modalidades do Triatleta: " + nome + " ===");
        nadar();
        pedalar();
        correr();
    }
}
public class atv3 {
    public static void main(String[] args) {
        Triatleta atletaUm = new Triatleta("Matheus");
        Triatleta atletaDois = new Triatleta("Paulo");
        atletaUm.mostrarModalidades();
        System.out.println("\n-----------------------------------\n");
        atletaDois.mostrarModalidades();
    }
}
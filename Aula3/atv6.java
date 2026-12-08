public class atv6 {
    private String numero;

    public atv6(String numero) {
        this.numero = numero;
    }
    public String getNumero() {
        return numero;
    }
    @Override
    public String toString() {
        return "Conta Bancária Nº: " + numero;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        atv6 outra = (atv6) obj;
        return numero != null ? numero.equals(outra.numero) : outra.numero == null;
    }
    public static void main(String[] args) {
        atv6 contaUm = new atv6("12345-X");
        atv6 contaDois = new atv6("12345-X");
        System.out.println("Teste do toString():");
        System.out.println(contaUm);
        System.out.println("\nTeste do equals():");
        boolean saoIguais = contaUm.equals(contaDois);
        System.out.println("As contas são iguais? " + (saoIguais ? "Sim" : "Não"));
    }
}
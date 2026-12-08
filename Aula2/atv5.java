public class atv5 {
    int codigo;
    String descricao;
    double valor;
    public atv5(int codigo, String descricao, double valor) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.valor = valor;
    }
    public void aplicarDesconto(double porcentagem) {
        double abatimento = this.valor * (porcentagem / 100);
        this.valor = this.valor - abatimento;
    }
    public void exibirDetalhes() {
        System.out.printf("ID: %d | Item: %s | Preço: R$ %.2f%n", codigo, descricao, valor);
    }
    public static void main(String[] args) {
        atv5 itemUm = new atv5(101, "Teclado Mecânico", 250.00);
        atv5 itemDois = new atv5(102, "Mouse Gamer", 120.00);
        itemUm.aplicarDesconto(10);
        itemDois.aplicarDesconto(15);
        System.out.println("--- Produtos com Desconto ---");
        itemUm.exibirDetalhes();
        itemDois.exibirDetalhes();
    }
}
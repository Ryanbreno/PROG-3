class Produto {
    private String nome;
    private double preco;
    private String codigoBarras;

    public Produto(String codigoBarras, String nome, double preco) {
        this.codigoBarras = codigoBarras;
        this.nome = nome;
        this.preco = preco;
    }
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public String getCodigoBarras() {
        return codigoBarras;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Produto outro = (Produto) obj;
        return codigoBarras != null ? codigoBarras.equals(outro.codigoBarras) : outro.codigoBarras == null;
    }

    @Override
    public String toString() {
        return "Cód: " + codigoBarras + " | Nome: " + nome + " | Preço: R$ " + String.format("%.2f", preco);
    }
}

class LivroMedia extends Produto {
    private String autor;

    public LivroMedia(String codigoBarras, String nome, double preco, String autor) {
        super(codigoBarras, nome, preco);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String toString() {
        return super.toString() + " | Autor: " + autor;
    }
}

class Cd extends Produto {
    private int numeroFaixas;

    public Cd(String codigoBarras, String nome, double preco, int numeroFaixas) {
        super(codigoBarras, nome, preco);
        this.numeroFaixas = numeroFaixas;
    }

    public int getNumeroFaixas() {
        return numeroFaixas;
    }
    @Override
    public String toString() {
        return super.toString() + " | Faixas: " + numeroFaixas;
    }
}
class Dvd extends Produto {
    private int duracao;

    public Dvd(String codigoBarras, String nome, double preco, int duracao) {
        super(codigoBarras, nome, preco);
        this.duracao = duracao;
    }

    public int getDuracao() {
        return duracao;
    }

    @Override
    public String toString() {
        return super.toString() + " | Duração: " + duracao + " min";
    }
}

public class atv8 {
    public static void buscarProduto(Produto procurado, Produto[] vetor) {
        for (int posicao = 0; posicao < vetor.length; posicao++) {
            if (vetor[posicao] != null && vetor[posicao].equals(procurado)) {
                System.out.println("Produto encontrado na posição: " + posicao);
                return;
            }
        }
        System.out.println("Produto não encontrado no vetor.");
    }
    public static void main(String[] args) {
        Produto[] estoque = new Produto[5];
        estoque[0] = new LivroMedia("7891001", "Java Básico", 89.90, "Ryan");
        estoque[1] = new Cd("7891002", "Rock Nacional", 29.90, 12);
        estoque[2] = new Dvd("7891003", "Filme de Ação", 45.00, 120);
        estoque[3] = new LivroMedia("7891004", "Estrutura de Dados", 110.00, "Gustavo");
        estoque[4] = new Cd("7891005", "Ao Vivo na Cidade", 35.50, 15);

        System.out.println("=== Catálogo da Loja ===");
        for (Produto item : estoque) {
            System.out.println(item);
        }
        System.out.println("\n=== Teste de Busca de Produtos ===");
        Produto buscaMesmoCodigo = new LivroMedia("7891001", "Java Básico", 89.90, "Ryan");
        Produto buscaCodigoDiferente = new LivroMedia("7899999", "Java Básico", 89.90, "Ryan");
        System.out.println("Buscando produto com mesmo código de barras (7891001):");
        buscarProduto(buscaMesmoCodigo, estoque);
        System.out.println("\nBuscando produto com código de barras diferente (7899999):");
        buscarProduto(buscaCodigoDiferente, estoque);
    }
}
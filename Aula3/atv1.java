public class atv1 {
    String titulo;
    String autor;

    public atv1() {
        this.titulo = "Sem Título";
        this.autor = "Autor Desconhecido";
    }
    public atv1(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }
    public void exibirDados() {
        System.out.println("Título: " + titulo + " | Autor: " + autor);
    }
    public static void main(String[] args) {
        atv1 obraPadrao = new atv1();
        atv1 obraCadastrada = new atv1("Estruturas de Dados", "Ryan");
        obraPadrao.exibirDados();
        obraCadastrada.exibirDados();
    }
}
abstract class Funcionario {
    private String nome;
    private String matricula;
    protected double salarioBase;

    public Funcionario(String nome, String matricula, double salarioBase) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }
    public abstract double calcularSalario();

    public String getNome() {
        return nome;
    }
    public String getMatricula() {
        return matricula;
    }

    public double getSalarioBase() {
        return salarioBase;
    }
}

class FuncionarioCLT extends Funcionario {
    public FuncionarioCLT(String nome, String matricula, double salarioBase) {
        super(nome, matricula, salarioBase);
    }

    @Override
    public double calcularSalario() {
        return salarioBase * 1.10;
    }
}

class FuncionarioComissionado extends Funcionario {
    private double comissao;

    public FuncionarioComissionado(String nome, String matricula, double salarioBase, double comissao) {
        super(nome, matricula, salarioBase);
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + comissao;
    }
}

public class atv2 {
    public static void main(String[] args) {
        Funcionario trabalhadorClt = new FuncionarioCLT("Ryan", "202401", 3000.00);
        Funcionario trabalhadorComissionado = new FuncionarioComissionado("Gustavo", "202402", 2500.00, 800.00);
        System.out.println("=== CÁLCULO DE SALÁRIOS ===");
        System.out.println("Funcionário: " + trabalhadorClt.getNome() + " | Matrícula: " + trabalhadorClt.getMatricula());
        System.out.println("Salário Base: R$ " + String.format("%.2f", trabalhadorClt.getSalarioBase()));
        System.out.println("Salário Final (CLT com 10%): R$ " + String.format("%.2f", trabalhadorClt.calcularSalario()));
        System.out.println("\n-----------------------------------\n");
        System.out.println("Funcionário: " + trabalhadorComissionado.getNome() + " | Matrícula: " + trabalhadorComissionado.getMatricula());
        System.out.println("Salário Base: R$ " + String.format("%.2f", trabalhadorComissionado.getSalarioBase()));
        System.out.println("Salário Final (Comissionado): R$ " + String.format("%.2f", trabalhadorComissionado.calcularSalario()));
    }
}
interface Pagamento {
    void processarPagamento(double valor);
    void cancelarPagamento();
}

class PagamentoCartao implements Pagamento {
    private String titular;
    public PagamentoCartao(String titular) {
        this.titular = titular;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento no cartão para " + titular + " no valor de R$ " + String.format("%.2f", valor));
    }
    @Override
    public void cancelarPagamento() {
        System.out.println("Cancelando cobrança no cartão de crédito de " + titular);
    }
}

class PagamentoPix implements Pagamento {
    private String chavePix;

    public PagamentoPix(String chavePix) {
        this.chavePix = chavePix;
    }
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Gerando chave Pix (" + chavePix + ") para pagamento de R$ " + String.format("%.2f", valor));
    }
    @Override
    public void cancelarPagamento() {
        System.out.println("Estornando transferência Pix associada à chave " + chavePix);
    }
}

class PagamentoBoleto implements Pagamento {
    private String codigoBarras;
    public PagamentoBoleto(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("Emitindo boleto (Cód: " + codigoBarras + ") no valor de R$ " + String.format("%.2f", valor));
    }
    @Override
    public void cancelarPagamento() {
        System.out.println("Cancelando registro do boleto " + codigoBarras + " no banco");
    }
}
public class atv4 {
    public static void main(String[] args) {
        Pagamento[] operacoes = new Pagamento[3];
        operacoes[0] = new PagamentoCartao("Vitor");
        operacoes[1] = new PagamentoPix("vitor@email.com");
        operacoes[2] = new PagamentoBoleto("34191.00000 12345.678901 23456.789012 8 89010000015000");
        double valorTransacao = 150.00;
        System.out.println("=== PROCESSANDO PAGAMENTOS ===");
        for (Pagamento forma : operacoes) {
            forma.processarPagamento(valorTransacao);
        }
        System.out.println("\n=== CANCELANDO PAGAMENTOS ===");
        for (Pagamento forma : operacoes) {
            forma.cancelarPagamento();
        }
    }
}
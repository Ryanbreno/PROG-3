enum StatusPedido {
    AGUARDANDO_PAGAMENTO,
    PAGO,
    ENVIADO,
    ENTREGUE,
    CANCELADO
}

class Pedido {
    private int numero;
    private double valor;
    private StatusPedido status;
    public Pedido(int numero, double valor) {
        this.numero = numero;
        this.valor = valor;
        this.status = StatusPedido.AGUARDANDO_PAGAMENTO;
    }

    public int getNumero() {
        return numero;
    }

    public double getValor() {
        return valor;
    }
    public StatusPedido getStatus() {
        return status;
    }
    public void setStatus(StatusPedido novoStatus) {
        this.status = novoStatus;
    }

    public void exibirSituacao() {
        System.out.print("Pedido Nº " + numero + " (R$ " + String.format("%.2f", valor) + "): ");
        switch (status) {
            case AGUARDANDO_PAGAMENTO:
                System.out.println("Aguardando confirmação do pagamento.");
                break;
            case PAGO:
                System.out.println("Pagamento aprovado! Preparando para envio.");
                break;
            case ENVIADO:
                System.out.println("O pedido foi enviado e está a caminho.");
                break;
            case ENTREGUE:
                System.out.println("Pedido entregue ao destinatário.");
                break;
            case CANCELADO:
                System.out.println("O pedido foi cancelado.");
                break;
        }
    }
}

public class atv5 {
    public static void main(String[] args) {
        Pedido pedidoUm = new Pedido(1001, 150.00);
        Pedido pedidoDois = new Pedido(1002, 89.90);
        Pedido pedidoTres = new Pedido(1003, 320.50);
        pedidoDois.setStatus(StatusPedido.PAGO);
        pedidoTres.setStatus(StatusPedido.ENVIADO);
        System.out.println("=== SITUAÇÃO DOS PEDIDOS ===");
        pedidoUm.exibirSituacao();
        pedidoDois.exibirSituacao();
        pedidoTres.exibirSituacao();
        System.out.println("\n=== ATUALIZANDO STATUS ===");
        pedidoUm.setStatus(StatusPedido.CANCELADO);
        pedidoDois.setStatus(StatusPedido.ENTREGUE);
        pedidoUm.exibirSituacao();
        pedidoDois.exibirSituacao();
    }
}
public class Pagamento {
    private int idPagamento;
    private String tipoPagamento;
    private double valorPago;

    public Pagamento(int idPagamento, String tipoPagamento, double valorPago) {
        this.idPagamento = idPagamento;
        this.tipoPagamento = tipoPagamento;
        this.valorPago = valorPago;
    }

    public void realizarPagamento() {
        System.out.println("PAGAMENTO: Processando pagamento de R$" + valorPago + " via " + tipoPagamento + "...");
        System.out.println("PAGAMENTO: Pagamento Aprovado.");
    }

    public void emitirComprovante() {
        System.out.println("COMPROVANTE: Pagamento de R$" + valorPago + " recebido.");
    }

}

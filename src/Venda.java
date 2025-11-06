import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Venda {
    private int idVenda;
    private LocalDate data;
    private double valorTotal;

    private List<Medicamento> produtosVendidos;

    public Venda (int idVenda) {
        this.idVenda = idVenda;
        this.data = LocalDate.now();
        this.valorTotal = 0.0;
        this.produtosVendidos = new ArrayList<>();
    }
    
    public void adicionarProduto(Medicamento medicamento) {
        this.produtosVendidos.add(medicamento);
        this.valorTotal += medicamento.getPreco();
        System.out.println("VENDA: Produto " + medicamento.getNome() + " adicionado. Total parcial: R$" + this.valorTotal);
    }

    public void emitirNotaFiscal() {
        System.out.println("---- NOTA FISCAL ----");
        System.out.println("ID da Venda: " + idVenda);
        System.out.println("Data: " + data);
        System.out.println("Produtos:");
        for (Medicamento med : produtosVendidos) {
            System.out.println("  - " + med.getNome() + " (R$ " + med.getPreco() + ")");
        }
        System.out.println("TOTAL: R$ " + valorTotal);
        System.out.println("---------------------");
    }
    
    
    public void realizarPagamento() {
        Pagamento pag = new Pagamento(this.idVenda, "Cartão de Crédito", this.valorTotal);
        pag.realizarPagamento();
        pag.emitirComprovante();
    }

    public int getIdVenda() {
        return idVenda;
    }

    public LocalDate getData() {
        return data;
    }

    public double getValorTotal() {
        return valorTotal;
    }


    public List<Medicamento> getProdutosVendidos() {
        return produtosVendidos;
    }

}

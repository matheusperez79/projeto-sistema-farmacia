import java.time.LocalDate;

public class Medicamento {
    private int id;
    private String nome;
    private int quantidade;
    private double preco;
    private LocalDate dataVencimento;
    private String fabricante;

    public Medicamento(int id, String nome, double preco, LocalDate dataVencimento, String fabricante) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.dataVencimento = dataVencimento;
        this.fabricante = fabricante;
    }

    public void consultarMedicamento() {
        System.out.println("MEDICAMENTO: Consultando " + nome + ", Preço: R$" + preco);
    }

    public void verificarValidade() {
        if (dataVencimento.isBefore(LocalDate.now())) {
            System.out.println("ALERTA: Medicamento " + nome + " está VENCIDO! (Venceu em: " + dataVencimento + ")");
        } else {
            System.out.println("INFO: Medicamento " + nome + " válido. (Vence em: " + dataVencimento + ")");
        }
    }

    public String getNome() {
        return nome;
    }
    
    public double getPreco() {
        return preco;
    }
}

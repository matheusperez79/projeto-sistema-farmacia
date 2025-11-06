import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private int idCliente;
    private String nome;
    private String cpf;
    private String email;

    private List<Venda> historicoCompras;

    public Cliente(int idCliente, String nome, String cpf, String email) {
        this.idCliente = idCliente;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.historicoCompras = new ArrayList<>();
    }

    public void consultarMedicamentos() {
        System.out.println("CLIENTE: Cliente " + nome + " está consultando medicamentos...");
    }

    public void realizarCompra(Venda novaVenda) {
        this.historicoCompras.add(novaVenda);
        System.out.println("CLIENTE: Compra (ID: " + novaVenda.getIdVenda() + ") realizada e adicionada ao histórico de " + nome);
    }

    public void consultarHistorico() {
        System.out.println("HISTÓRICO de " + nome + ":");
        if (historicoCompras.isEmpty()) {
            System.out.println("  Nenhuma compra registrada.");
        } else {
            for (Venda v : historicoCompras) {
                System.out.println("  - ID Venda: " + v.getIdVenda() + ", Data: " + v.getData() + ", Valor: R$" + v.getValorTotal());
            }
        }
    }

    public String getNome() {
        return nome;
    }
}

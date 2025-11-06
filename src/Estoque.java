import java.util.ArrayList;
import java.util.List;

public class Estoque {
    private int idEstoque;
    private double quantidadeTotal;

    private List<Medicamento> medicamentos;

    public Estoque(int idEstoque) {
        this.idEstoque = idEstoque;
        this.medicamentos = new ArrayList<>();
        this.quantidadeTotal = 0;
    }

    public void consultarEstoque() {
        System.out.println("ESTOQUE: Consultando itens. Total de tipos de medicamentos: " + medicamentos.size());
    }

    public void atualizarEstoque(Medicamento med, int quantidade) {
        if (!medicamentos.contains(med)) {
            medicamentos.add(med);
        }
        this.quantidadeTotal += quantidade;
        System.out.println("ESTOQUE: Estoque do " + med.getNome() + " atualizado.");
    }

    public void verificarValidade() {
        System.out.println("ESTOQUE: Verificando validade de todos os lotes...");
        for (Medicamento med : medicamentos) {
            med.verificarValidade();
        }
    }

}

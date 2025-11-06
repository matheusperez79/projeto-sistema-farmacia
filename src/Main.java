
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("=== 1. Configuração Inicial do Sistema ===");
        
        Administrador admin = new Administrador(1, "Matheus Perez", "NIVEL_5");
        Atendente atend = new Atendente(2, "Francisco Sanches");
        Cliente cliente = new Cliente(101, "Vinicius Molo", "123.456.789-00", "viniciao@email.com");

        Estoque estoque = new Estoque(1); 

        System.out.println("Atores criados: " + admin.getNome() + ", " + atend.getNome() + ", " + cliente.getNome());
        System.out.println("----------------------------------------------");
        
        System.out.println("=== 2. Ações do Administrador (Cadastrar Estoque) ===");
        
        admin.entrarNoSistema();

        LocalDate validade1 = LocalDate.of(2026, 12, 31);
        Medicamento dipirona = new Medicamento(1, "Dipirona", 12.50, validade1, "MedGen");
        
        LocalDate validade2 = LocalDate.of(2024, 5, 1); 
        Medicamento paracetamol = new Medicamento(2, "Paracetamol", 8.00, validade2, "Farmaco");

        admin.cadastrarMedicamento(); 
        estoque.atualizarEstoque(dipirona, 100); 
        estoque.atualizarEstoque(paracetamol, 50); 

        System.out.println("\n--- Verificando Validade (Ação do Admin) ---");
        admin.controlarEstoque();
        estoque.verificarValidade();
        
        System.out.println("----------------------------------------------");

        
        
        System.out.println("=== 3. Ações do Atendente e Cliente (Realizar Venda) ===");
        
        atend.entrarNoSistema();
        
        cliente.consultarMedicamentos();
        atend.consultarDisponibilidade();

        atend.realizarVenda();

        Venda venda1 = new Venda(1);
        System.out.println("Nova venda (ID: " + venda1.getIdVenda() + ") criada em " + venda1.getData());

        venda1.adicionarProduto(dipirona);
        venda1.adicionarProduto(paracetamol);
        
        System.out.println("\n--- Pagamento e Nota Fiscal ---");
        venda1.realizarPagamento();
        venda1.emitirNotaFiscal(); 
        
        cliente.realizarCompra(venda1);
        
        System.out.println("----------------------------------------------");

        
        
        System.out.println("=== 4. Ações do Cliente (Verificar Histórico) ===");

        cliente.consultarHistorico();
        
        System.out.println("\n--- Cliente comprando novamente ---");
        
        Venda venda2 = new Venda(2);
        venda2.adicionarProduto(dipirona);
        venda2.realizarPagamento();
        cliente.realizarCompra(venda2);
        
        System.out.println("\n--- Consultando Histórico Atualizado ---");
        cliente.consultarHistorico();
        
        System.out.println("----------------------------------------------");
        System.out.println("=== Simulação Concluída ===");
    }
}
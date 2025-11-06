public class Administrador extends Funcionario implements IControladorEstoque{ 
    private String nivelAcesso;

    public Administrador (int id, String nome, String nivelAcesso) {
        super(id, nome);
        this.nivelAcesso = nivelAcesso;
    }

    public void cadastrarMedicamento() {
        System.out.println("ADMIN: Cadastrando novo medicamento...");
    }
    public void atualizarPreco() {
        System.out.println("ADMIN: Atualizando preços...");
    }
    public void gerarRelatorios() {
        System.out.println("ADMIN: gerando relatórios...");
    }


    public void gerenciarContasFuncionarios() {
        System.out.println("ADMIN: Gerenciando contas de atendentes...");
    }

    @Override
    public void controlarEstoque() {
        System.out.println("ADMIN: Fazendo o controle de estoque...");
    }

    @Override
    public void entrarNoSistema() {
        System.out.println("Administrador " + getNome() + " entrou...");
    }

}

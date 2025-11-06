public class Atendente extends Funcionario {

    public Atendente (int id, String nome) {
        super(id, nome);
    }

    public void realizarVenda() {
        System.out.println("ATENDENTE: Iniciando nova venda...");
    }

    public void consultarDisponibilidade() {
        System.out.println("ATENDENTE: Consultando disponibilidade do produto...");
    }

    @Override
    public void entrarNoSistema() {
        System.out.println("Atendente " + getNome() + " entrou no sistema.");
    }
}

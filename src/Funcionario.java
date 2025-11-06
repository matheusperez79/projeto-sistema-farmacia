public abstract class Funcionario {
    private int id;
    private String nome;
    
    public Funcionario (int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public abstract void entrarNoSistema();

    public String getNome() {
        return nome;
    }
}

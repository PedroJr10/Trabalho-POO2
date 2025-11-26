// Classe ContatoPessoal
public class ContatoPessoal extends Contato {
    private String dataAniversario;

    public ContatoPessoal(String nome, Endereco endereco, String dataAniversario) {
        super(nome, endereco);
        this.dataAniversario = dataAniversario;
    }

    @Override
    public String toString() {
        return super.toString() + "\nAniversário: " + dataAniversario;
    }
}

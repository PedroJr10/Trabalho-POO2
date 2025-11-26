// Classe ContatoProfissional
public class ContatoProfissional extends Contato {
    private String empresa;
    private String cargo;

    public ContatoProfissional(String nome, Endereco endereco, String empresa, String cargo) {
        super(nome, endereco);
        this.empresa = empresa;
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return super.toString() + "\nEmpresa: " + empresa + "\nCargo: " + cargo;
    }
}


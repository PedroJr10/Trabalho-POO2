// Classe Agenda
import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<Contato> contatos;

    public Agenda() {
        contatos = new ArrayList<>();
    }

    public void adicionarContato(Contato contato) {
        contatos.add(contato);
    }

    public void removerContato(String nome) {
        contatos.removeIf(c -> c.getNome().equalsIgnoreCase(nome));
    }

    public Contato buscarPorNome(String nome) {
        for (Contato c : contatos) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        return null;
    }

    public void listarTodos() {
        for (Contato c : contatos) {
            System.out.println(c);
            System.out.println("-------------------");
        }
    }

    public void editarContato(String nome, String novoNome) {
        Contato c = buscarPorNome(nome);
        if (c != null) {
            c.setNome(novoNome);
        }
    }
}

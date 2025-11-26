// Classe Main
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();
        int opcao;

        do {
            System.out.println("=== MENU AGENDA ===");
            System.out.println("1 - Adicionar Contato");
            System.out.println("2 - Listar Contatos");
            System.out.println("3 - Buscar Contato");
            System.out.println("4 - Editar Contato");
            System.out.println("5 - Remover Contato");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Rua: ");
                    String rua = sc.nextLine();
                    System.out.print("Cidade: ");
                    String cidade = sc.nextLine();
                    System.out.print("Estado: ");
                    String estado = sc.nextLine();
                    System.out.print("CEP: ");
                    String cep = sc.nextLine();
                    Endereco end = new Endereco(rua, cidade, estado, cep);

                    Contato contato = new Contato(nome, end);
                    System.out.print("Telefone: ");
                    contato.adicionarTelefone(sc.nextLine());
                    System.out.print("Email: ");
                    contato.adicionarEmail(sc.nextLine());

                    agenda.adicionarContato(contato);
                    break;

                case 2:
                    agenda.listarTodos();
                    break;

                case 3:
                    System.out.print("Nome para buscar: ");
                    String busca = sc.nextLine();
                    Contato encontrado = agenda.buscarPorNome(busca);
                    System.out.println(encontrado != null ? encontrado : "Contato não encontrado.");
                    break;

                case 4:
                    System.out.print("Nome do contato a editar: ");
                    String antigo = sc.nextLine();
                    System.out.print("Novo nome: ");
                    String novo = sc.nextLine();
                    agenda.editarContato(antigo, novo);
                    break;

                case 5:
                    System.out.print("Nome do contato a remover: ");
                    String remover = sc.nextLine();
                    agenda.removerContato(remover);
                    break;
            }
        } while (opcao != 0);

        sc.close();
    }
}
    
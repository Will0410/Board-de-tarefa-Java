import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Board board = new Board();

        boolean sair = false;
        while (!sair) {
            System.out.println("\n--- Board de Tarefas ---");
            System.out.println("1. Adicionar tarefa");
            System.out.println("2. Listar tarefas");
            System.out.println("3. Concluir tarefa");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine(); // consumir a quebra de linha

            switch (opcao) {
                case 1:
                    System.out.print("Título da tarefa: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Descrição: ");
                    String descricao = scanner.nextLine();
                    board.adicionarTarefa(new Tarefa(titulo, descricao));
                    break;
                case 2:
                    board.listarTarefas();
                    break;
                case 3:
                    System.out.print("Número da tarefa a concluir: ");
                    int numero = scanner.nextInt();
                    board.concluirTarefa(numero - 1);
                    break;
                case 4:
                    sair = true;
                    System.out.println("Encerrando o Board de Tarefas...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}

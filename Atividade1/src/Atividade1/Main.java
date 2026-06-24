import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArvoreLivros catalogo = new ArvoreLivros();

        catalogo.inserir(new Livro("Dom Casmurro", "Machado de Assis", 1899));
        catalogo.inserir(new Livro("O Hobbit", "J. R. R. Tolkien", 1937));
        catalogo.inserir(new Livro("1984", "George Orwell", 1949));
        catalogo.inserir(new Livro("A Revolucao dos Bichos", "George Orwell", 1945));
        catalogo.inserir(new Livro("Harry Potter", "J. K. Rowling", 1997));
        catalogo.inserir(new Livro("O Pequeno Principe", "Antoine de Saint-Exupery", 1943));
        catalogo.inserir(new Livro("Memorias Postumas", "Machado de Assis", 1881));
        catalogo.inserir(new Livro("Senhor dos Aneis", "J. R. R. Tolkien", 1954));

        int opcao;

        do {

            System.out.println("\n===== CATÁLOGO DE LIVROS =====");
            System.out.println("1 - Inserir Livro");
            System.out.println("2 - Buscar Livro");
            System.out.println("3 - Remover Livro");
            System.out.println("4 - Exibir Em Ordem");
            System.out.println("5 - Exibir Pré-Ordem");
            System.out.println("6 - Exibir Pós-Ordem");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {

                case 1:

                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();

                    System.out.print("Ano: ");
                    int ano = Integer.parseInt(scanner.nextLine());

                    catalogo.inserir(
                            new Livro(titulo, autor, ano)
                    );

                    System.out.println("Livro cadastrado com sucesso.");
                    break;

                case 2:

                    System.out.print("Título para busca: ");
                    titulo = scanner.nextLine();

                    Livro livro = catalogo.buscar(titulo);

                    if (livro != null) {
                        System.out.println(livro);
                    } else {
                        System.out.println("Livro não encontrado.");
                    }

                    break;

                case 3:

                    System.out.print("Título para remoção: ");
                    titulo = scanner.nextLine();

                    catalogo.remover(titulo);

                    System.out.println("Operação concluída.");
                    break;

                case 4:
                    catalogo.exibirEmOrdem();
                    break;

                case 5:
                    catalogo.exibirPreOrdem();
                    break;

                case 6:
                    catalogo.exibirPosOrdem();
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
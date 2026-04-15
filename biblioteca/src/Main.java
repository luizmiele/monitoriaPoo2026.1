public class Main {
    public static void main(String[] args) {

        Biblioteca biblioteca1 = new Biblioteca("Biblioteca Central");


        Livro livro1 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", "12345");
        Livro livro2 = new Livro("1984", "George Orwell", "67890");
        Livro livro3 = new Livro("A Revolução dos Bichos", "George Orwell", "54321");

        biblioteca1.adicionarLivro(livro1);
        biblioteca1.adicionarLivro(livro2);
        biblioteca1.adicionarLivro(livro3);

        System.out.println("--- Livros disponíveis ---");
        biblioteca1.listarDisponiveis();


        Usuario usuario1 = new Usuario("Alice", "111.222.333-44");
        Usuario usuario2 = new Usuario("Bob", "555.666.777-88");
        Usuario usuario3 = new Usuario("Charlie", "999.000.111-22");

        biblioteca1.cadastrarUsuario(usuario1);
        biblioteca1.cadastrarUsuario(usuario2);
        biblioteca1.cadastrarUsuario(usuario3);

        System.out.println("\n--- Emprestando livros ---");
        biblioteca1.emprestar("12345", "111.222.333-44");

        System.out.println("\n--- Livros emprestados para Alice ---");
        usuario1.listarEmprestimos();

    }
}
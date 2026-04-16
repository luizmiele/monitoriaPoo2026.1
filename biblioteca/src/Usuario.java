import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private String cpf;
    private List<Livro> livrosEmprestados;

    public Usuario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.livrosEmprestados = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }

    public void pegarLivro(Livro livro) {
        livrosEmprestados.add(livro);
    }

    public void devolverLivro(Livro livro) {
        livrosEmprestados.remove(livro);
    }

    public List<Livro> getLivrosEmprestados() {
        return livrosEmprestados;
    }

    public void listarEmprestimos() {
        if(livrosEmprestados.isEmpty()){
            System.out.println("Nenhum livro emprestado.");
        } else {
            System.out.println("Livros emprestados por " + nome + ":");
            for (Livro l : livrosEmprestados) {
                System.out.println("- " + l.getTitulo() + " de " + l.getAutor());
            }
        }
    }
}
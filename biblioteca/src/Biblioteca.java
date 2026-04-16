import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nome;
    private List<Livro> livros;
    private List<Usuario> usuarios;

    public Biblioteca(String nome) {
        this.nome = nome;
        this.livros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void emprestar(String codigo, String cpf) {
        Livro livro = buscarLivro(codigo);
        Usuario usuario = buscarUsuario(cpf);

        if(livro == null){
            System.out.println("Livro não encontrado.");
            return;
        }
        if(usuario == null){
            System.out.println("Usuário não encontrado.");
            return;
        }

        if(!livro.isDisponivel()){
            System.out.println("Livro indisponível.");
            return;
        }

        usuario.pegarLivro(livro);
        livro.setDisponivel(false);

        System.out.println("Livro "+ livro.getTitulo() + "emprestado com sucesso para " + usuario.getNome() + ".");
    }

    public void devolver(String isbn, String cpf) {
        Livro livro = buscarLivro(isbn);
        Usuario usuario = buscarUsuario(cpf);

        // TODO: valide se livro e usuário existem
            if(livro == null){
                System.out.println("Livro não encontrado.");
                return;
            }

            if(usuario == null){
                System.out.println("Usuário não encontrado.");
                return;
            }
        // TODO: marque o livro como disponível
        livro.setDisponivel(true);
        // TODO: chame usuario.devolverLivro(livro)
        usuario.devolverLivro(livro);
        // TODO: imprima uma mensagem de confirmação
        System.out.println("Devolucao do livro: "+ livro.getTitulo() +"realizada com sucesso pelo usuario " + usuario.getNome() + ".");
    }

    public void listarDisponiveis() {
        System.out.println("Livros disponíveis na biblioteca " + nome + ":");
        boolean algumDisponivel = false;

        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                System.out.println("- " + livro.getTitulo() + " de " + livro.getAutor());
                algumDisponivel = true;
            }
        }
        if(!algumDisponivel){
            System.out.println("Nenhum livro disponível no momento.");
        }
    }

    private Livro buscarLivro(String codigo) {
        for (Livro l : livros) {
            if (l.getCodigo().equals(codigo))
                return l;
        }
        return null;
    }

    private Usuario buscarUsuario(String cpf) {
        for (Usuario u : usuarios) {
            if (u.getCpf().equals(cpf)) return u;
        }
        return null;
    }

    public void salvarDados(){
        Repositorio.salvarLivros(livros);
        Repositorio.salvarUsuarios(usuarios);
        Repositorio.salvarEmprestimos(usuarios);
    }

    public void carregarDados(){
        List<Livro> livrosCarregados = Repositorio.carregarLivros();
        List<Usuario> usuariosCarregados = Repositorio.carregarUsuarios();
        this.livros = livrosCarregados;
        this.usuarios = usuariosCarregados;

        Repositorio.carregarEmprestimos(usuarios, livros);
        System.out.println("Dados carregados com sucesso.");
    }
}
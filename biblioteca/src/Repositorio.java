import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Repositorio {

    private static final String ARQUIVO_LIVROS = "livros.txt";
    private static final String ARQUIVO_USUARIOS = "usuarios.txt";
    private static final String ARQUIVO_BIBLIOTECAS = "emprestimos.txt";

    // salvar / cadastrar

    public static void salvarLivros(List<Livro> livros){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_LIVROS))) {
            for (Livro livro : livros) {
                String linha = String.format("%s;%s;%s;%b", livro.getTitulo(), livro.getAutor(), livro.getCodigo(), livro.isDisponivel());
                writer.write(linha);
                writer.newLine();
            }
        }catch(IOException e){
            System.out.println("Erro ao salvar livros: " + e.getMessage());
        }
    }

    public static void salvarUsuarios(List<Usuario> usuarios){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_USUARIOS))) {
            for (Usuario usuario : usuarios) {
                String linha = String.format("%s;%s", usuario.getNome(), usuario.getCpf());
                writer.write(linha);
                writer.newLine();
            }
        }catch(IOException e){
            System.out.println("Erro ao salvar usuários: " + e.getMessage());
        }
    }

    public static void salvarEmprestimos(List<Usuario> usuarios){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_BIBLIOTECAS))) {
            for (Usuario usuario : usuarios) {
                for (Livro livro : usuario.getLivrosEmprestados()) {
                    String linha = String.format("%s;%s", usuario.getCpf(), livro.getCodigo());
                    writer.write(linha);
                    writer.newLine();
                }
            }
        }catch(IOException e){
            System.out.println("Erro ao salvar empréstimos: " + e.getMessage());
        }
    }

    // carregar / ler

    public static List<Livro> carregarLivros(){
        List<Livro> livros = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader (new FileReader(ARQUIVO_LIVROS))){
            String linha;

            while((linha = reader.readLine()) != null){
                String[] partes = linha.split(";");

                Livro livro = new Livro(partes[0], partes[1], partes[2]);
                livro.setDisponivel(Boolean.parseBoolean(partes[3]));
                livros.add(livro);
            }
        }catch (FileNotFoundException e){
            System.out.println("Arquivo de livros não encontrado");
        } catch (IOException e){
            System.out.println("Erro ao carregar livros: " + e.getMessage());
        }
        return livros;
    }

    public static List<Usuario> carregarUsuarios(){
        List<Usuario> usuarios = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader (new FileReader(ARQUIVO_USUARIOS))){
            String linha;

            while((linha = reader.readLine()) != null){
                String[] partes = linha.split(";");

                Usuario usuario = new Usuario(partes[0], partes[1]);
                usuarios.add(usuario);
            }
        }catch (FileNotFoundException e){
            System.out.println("Arquivo de usuários não encontrado");
        } catch (IOException e){
            System.out.println("Erro ao carregar usuários: " + e.getMessage());
        }
        return usuarios;
    }

    public static void carregarEmprestimos(List<Usuario> usuarios, List<Livro> livros){
        try (BufferedReader reader = new BufferedReader (new FileReader(ARQUIVO_BIBLIOTECAS))){
            String linha;
            while((linha = reader.readLine()) != null){
                String[] partes = linha.split(";");
                String cpf = partes[0];
                String codigo = partes[1];

                Usuario usuario = null;
                for(Usuario u : usuarios){
                    if(u.getCpf().equals(cpf)){
                        usuario = u;
                        break;
                    }
                }

                Livro livro = null;
                for(Livro l : livros){
                    if(l.getCodigo().equals(codigo)){
                        livro = l;
                        break;
                    }
                }

                if(usuario != null && livro != null){
                    usuario.pegarLivro(livro);
                    livro.setDisponivel(false);
                }
            }
        }catch (FileNotFoundException e){
            System.out.println("Arquivo de empréstimos não encontrado");
        } catch (IOException e){
            System.out.println("Erro ao carregar empréstimos: " + e.getMessage());
        }
    }

}

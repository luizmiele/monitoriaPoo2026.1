public class Livro {
    private String titulo;
    private String autor;
    private String codigo;

    private boolean disponivel;

    public Livro(String titulo, String autor, String codigo) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.disponivel = true;
    }

    public String getCodigo() {
        return codigo;
    }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { /* TODO */ }

    @Override
    public String toString() {
        String status = disponivel ? "disponível" : "indisponível";
        return String.format("Livro: %s, de %s está  %s.", titulo, autor, status);
    }
}

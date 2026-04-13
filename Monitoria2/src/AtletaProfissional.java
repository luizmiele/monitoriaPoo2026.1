public class AtletaProfissional extends Maratona{
    private double peso;

    public AtletaProfissional(String name, String sexo, int idade, double altura, double peso) {
        super(name, sexo, idade, altura);
        this.peso = peso;
    }

    public double getPeso() {
        return peso;
    }
}

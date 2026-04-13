public class AtletaAmador extends Maratona {
    private boolean atestado;

    public AtletaAmador(String name, String sexo, int idade, double altura, boolean atestado) {
        super(name, sexo, idade, altura);
        this.atestado = atestado;
    }
}

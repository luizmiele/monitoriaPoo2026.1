public class QuartoLuxo extends Quarto{

    public QuartoLuxo(int numero) {
        super(numero, 300.0);
    }

    @Override
    public String getTipo() {
        return "Luxo";
    }
}

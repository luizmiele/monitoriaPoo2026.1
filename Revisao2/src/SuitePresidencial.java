public class SuitePresidencial extends Quarto{

    public SuitePresidencial(int numero) {
        super(numero, 500.0);
    }

    @Override
    public String getTipo() {
        return "Suite Presidencial";
    }
}

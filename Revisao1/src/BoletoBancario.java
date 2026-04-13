public class BoletoBancario implements Pagavel{

    private String codigoBarras;

    public BoletoBancario(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    @Override
    public void pagar(double valor) throws Exception {
        if (valor <= 0) {
            throw new Exception("Valor de pagamento inválido.");
        }
        System.out.println("Pagamento de R$ " + valor + " realizado com boleto bancário. Código de barras: " + codigoBarras);
    }
}

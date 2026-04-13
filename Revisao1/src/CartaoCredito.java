public class CartaoCredito extends Cartao{

    private double limite;

    public CartaoCredito(String numero, String dataValidade, double limite) {
        super(numero, dataValidade);
        this.limite = limite;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    @Override
    public void pagar(double valor) throws Exception{
        if (valor <= 0) {
            throw new Exception("Valor de pagamento inválido.");
        }
        if (valor > limite) {
            throw new Exception("Limite de crédito excedido.");
        }
        limite -= valor;
        System.out.println("Pagamento de R$ " + valor + " realizado com cartão de crédito " + getNumero() + ". Limite restante: R$ " + limite);
    }
}

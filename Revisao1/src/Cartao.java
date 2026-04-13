public class Cartao implements Pagavel{
    private String numero;
    private String dataValidade;

    public Cartao(String numero, String dataValidade) {
        this.numero = numero;
        this.dataValidade = dataValidade;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(String dataValidade) {
        this.dataValidade = dataValidade;
    }

    @Override
    public void pagar(double valor) throws Exception {
        if (valor <= 0) {
            throw new Exception("Valor de pagamento inválido.");
        }
        System.out.println("Pagamento de R$ " + valor + " realizado com cartão " + numero);
    }
}

public class FreeLancer extends Vendedor{

    private int diasTrabalhado;
    private double valorDia;

    public FreeLancer(String nome, String cpf, int diasTrabalhado, double valorDia) {
        super(nome, cpf);
        this.diasTrabalhado = diasTrabalhado;
        this.valorDia = valorDia;
    }

    public int getDiasTrabalhado() {
        return diasTrabalhado;
    }

    public void setDiasTrabalhado(int diasTrabalhado) {
        this.diasTrabalhado = diasTrabalhado;
    }

    public double getValorDia() {
        return valorDia;
    }

    public void setValorDia(double valorDia) {
        this.valorDia = valorDia;
    }
}

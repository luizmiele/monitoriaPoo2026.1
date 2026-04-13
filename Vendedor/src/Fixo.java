public class Fixo extends Vendedor{
    private double Salario;
    private double Comissao;
    private double salarioBruto;

    public Fixo(String nome, String cpf, double Salario, double Comissao) {
        super(nome, cpf);
        this.Salario = Salario;
        this.Comissao = Comissao;
        this.salarioBruto = Salario;
    }

    public double getSalario() {
        return Salario;
    }

    public void setSalario(double salario) {
        Salario = salario;
    }

    public double getComissao() {
        return Comissao;
    }

    public void setComissao(double comissao) {
        Comissao = comissao;
    }

    public double getSalarioBruto() {
        return salarioBruto;
    }

    public void setSalarioBruto(double salarioBruto) {
        this.salarioBruto = salarioBruto;
    }

    public void calcularSalario(double valorVenda){
        salarioBruto += valorVenda * (Comissao / 100);
    }

    @Override
    public String toString(){
        return "Vendedor: " + nome + "\nCPF: " + cpf + "\nSalário Fixo: R$" + Salario + "\nComissão: " + Comissao + "%\nSalário Bruto: R$" + salarioBruto;
    }
}

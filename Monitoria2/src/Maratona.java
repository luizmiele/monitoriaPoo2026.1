public class Maratona {
    protected String name;
    protected String sexo;
    protected int idade;
    protected double altura;

    public Maratona(String name, String sexo, int idade, double altura) {
        this.name = name;
        this.sexo = sexo;
        this.idade = idade;
        this.altura = altura;
    }

    public String getName() {
        return name;
    }

    public int getIdade() {
        return idade;
    }

    public double getAltura() {
        return altura;
    }


    @Override
    public String toString() {
        return "Atleta {" +
                "name='" + name + '\'' +
                ", sexo='" + sexo + '\'' +
                ", idade=" + idade +
                ", altura=" + altura +
                '}';
    }

    public String verificaSitucao(){
        if (idade >= 18 || altura >= 1.80) {
            return "Apto para participar da maratona.";
        } else {
            return "Não apto para participar da maratona.";
        }
    }

}

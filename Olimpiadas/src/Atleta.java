public abstract class Atleta implements Olimpiadas{
    private String nome;
    private double peso;
    private String modalidade;
    private static int totalParticipantes = 0;
    private Pais pais;

    public Atleta() {
    }
    public Atleta(String nome, double peso, Pais pais) {
        this.nome = nome;
        this.peso = peso;
        this.pais = pais;
    }

    public String getNome() {
        return nome;
    }

    public double getPeso() {
        return peso;
    }

    public String getModalidade() {
        return modalidade;
    }

    public static int getTotalParticipantes() {
        return totalParticipantes;
    }

    public Pais getPais() {
        return pais;
    }

   public void setModalidade(){
        this.modalidade = modalidade;
   }
final int  pesoMaximo = 90;
   @Override
    public String verificaSituacao() {
       if (peso > pesoMaximo) {
           this.modalidade = "peso pesado";
           totalParticipantes++;
           return "Participará";
       } else if (peso >= 60 && peso <= pesoMaximo) {
           this.modalidade = "peso médio";
           totalParticipantes++;
           return "Participará";
       } else {
           return "Não participará";
       }
   }
}

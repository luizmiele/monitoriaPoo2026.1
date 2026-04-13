public class Main {
    public static void main(String[] args) {

        Pais brasil = new Pais("Brasil");
        Pais eua = new Pais("EUA");

        Atleta atleta1 = new Atleta("João", 95, brasil);
        Atleta atleta2 = new Atleta("Maria", 75, brasil);
        Atleta atleta3 = new Atleta("Carlos", 55, eua);

        String situacaoAtleta1 = atleta1.verificaSituacao();
        String situacaoAtleta2 = atleta2.verificaSituacao();
        String situacaoAtleta3 = atleta3.verificaSituacao();

        System.out.println("=== Total de Participantesw ===");
        System.out.println("Total de Participantes: " + Atleta.getTotalParticipantes());

        System.out.println("\n=== Dados dos Atletas ===");
        System.out.println("Atleta: " + atleta1.getNome());
        System.out.println("Peso: " + atleta1.getPeso());
        System.out.println("Modalidade: " + atleta1.getModalidade());
        System.out.println("Situação: " + situacaoAtleta1 +"\n" );


        System.out.println("Atleta: " + atleta2.getNome());
        System.out.println("Peso: " + atleta2.getPeso());
        System.out.println("Modalidade: " + atleta2.getModalidade());
        System.out.println("Situação: " + situacaoAtleta2 +"\n" );


        System.out.println("Atleta: " + atleta3.getNome());
        System.out.println("Peso: " + atleta3.getPeso());
        System.out.println("Modalidade: " + atleta3.getModalidade());
        System.out.println("Situação: " + situacaoAtleta3 +"\n" );
    }
}
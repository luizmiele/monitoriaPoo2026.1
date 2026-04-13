public class QuartoDisponivelExcpection extends Exception{

    public QuartoDisponivelExcpection(int numero) {
        super("Quarto  " + numero + " não está disponível para reserva.");
    }
}

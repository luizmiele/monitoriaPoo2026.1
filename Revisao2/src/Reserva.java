import java.util.Date;

public class Reserva {
    private Quarto quarto;
    private Date dataInicio;
    private Date dataFim;

    public Reserva(Quarto quarto, Date dataInicio, Date dataFim) throws QuartoDisponivelExcpection, DataInvalidaException{
        if (!quarto.isDisponivel()){
            throw new QuartoDisponivelExcpection(quarto.getNumero());
        }
        if(!dataFim.after(dataInicio)){
            throw new DataInvalidaException();
        }

        this.quarto = quarto;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        quarto.setDisponivel(false);
    }

    public int calcularDias(){
        long diff = dataFim.getTime() - dataInicio.getTime();
        return (int) (diff / (1000 * 60 * 60 * 24));
    }

    public double calcularValorTotal() {
        return calcularDias() * quarto.getPrecoDiaria();
    }

    @Override
    public String toString() {
        return "Reserva: " +
                "quarto=" + quarto +
                "| Dias: " + calcularDias() +
                "| Valor Total = " + calcularValorTotal() +
                '}';
    }
}

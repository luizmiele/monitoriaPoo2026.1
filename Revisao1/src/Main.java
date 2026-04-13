public class Main {
    public static void main(String[] args) {

       CartaoCredito cartao = new CartaoCredito("1234 5678 9012 3456", "12/25", 5000.00);
       BoletoBancario boleto = new BoletoBancario("23793.38128 60001.000000 00000.000000 1 67890000000000");
       Pix pix = new Pix("chavepix@teste.com");

        System.out.println("Realizando pagamentos:");

        try {
            cartao.pagar(1500.00);
        } catch (Exception e) {
            System.out.println("Erro ao pagar com cartão de crédito: " + e.getMessage());
        }

        try {
            boleto.pagar(200.00);
        } catch (Exception e) {
            System.out.println("Erro ao pagar com boleto bancário: " + e.getMessage());
        }

        try {
            pix.pagar(300.00);
        } catch (Exception e) {
            System.out.println("Erro ao pagar com Pix: " + e.getMessage());
        }

        try {
            cartao.pagar(10000.00); // Tentativa de pagamento que excede o limite
        } catch (Exception erro) {
            System.out.println("Erro ao pagar com cartão de crédito: " + erro.getMessage());
        }

        try {
            pix.pagar(-50.00); // Tentativa de pagamento com valor inválido
        } catch (Exception e) {
            System.out.println("Erro ao pagar com Pix: " + e.getMessage());
        }

        try {
            cartao.pagar(0.0);
        }catch (Exception e) {
            System.out.println("Erro ao pagar: " + e.getMessage());
        }
    }
}
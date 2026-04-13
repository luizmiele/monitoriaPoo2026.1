import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Fixo vendedorFixo1 = new Fixo("João", "123.456.789-00", 2000.0, 5.0);
        Fixo vendedorFixo2 = new Fixo("Maria", "987.654.321-00", 2500.0, 7.0);

        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Registrar venda para " + vendedorFixo1.getNome());
            System.out.println("2 - Registrar venda para " + vendedorFixo2.getNome());
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();


            if (opcao == 1) {
                System.out.println("Digite o valor da venda para " + vendedorFixo1.getNome() + ": ");
                double valorVenda = sc.nextDouble();
                vendedorFixo1.calcularSalario(valorVenda);
                System.out.println("Venda Registrada com sucesso para " + vendedorFixo1.getNome());
            } else if (opcao == 2) {
                System.out.println("Digite o valor da venda para " + vendedorFixo2.getNome() + ": ");
                double valorVenda = sc.nextDouble();
                vendedorFixo2.calcularSalario(valorVenda);
                System.out.println("Venda Registrada com sucesso para " + vendedorFixo2.getNome());
            } else if (opcao != 3) {
                System.out.println("Opção inválida. Por favor, escolha uma opção válida.");
            }
        }

        System.out.println("\n===== Relatorio =====");
        System.out.println(vendedorFixo1.toString());
        System.out.println(vendedorFixo2.toString());

    }
}
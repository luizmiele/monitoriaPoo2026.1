import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca1 = new Biblioteca("Biblioteca Central");

        biblioteca1.carregarDados();

        biblioteca1.salvarDados();
        sc.close();

    }
}
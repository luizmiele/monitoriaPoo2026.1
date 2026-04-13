import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        AtletaAmador atletaAmador1 = new AtletaAmador("João", "Masculino", 25, 1.75, true);
        AtletaAmador atletaAmador2 = new AtletaAmador("Maria", "Feminino", 17, 1.65, false);
        AtletaProfissional atletaProfissional1 = new AtletaProfissional("Pedro", "Masculino", 30, 1.85, 80);

        System.out.println(atletaAmador1);
        System.out.println(atletaAmador1.verificaSitucao());
        System.out.println();


        System.out.println(atletaAmador2);
        System.out.println(atletaAmador2.verificaSitucao());
        System.out.println();

        System.out.println(atletaProfissional1);
        System.out.println(atletaProfissional1.verificaSitucao());
        System.out.println();

    }
}
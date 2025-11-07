import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Hvor mange tal vil du tjekke? ");
        int antal = input.nextInt();
        int positive = 0;
        int negative = 0;
        int nul = 0;
        int talListe[] = new int[antal];

        for (int i = 0; i < antal; i++) {
            System.out.println("Intast tal: " + i + ": ");
            int tal = input.nextInt();
            talListe[i] = tal;
if(tal>0) {
    positive++;
}else if (tal<0) {
        negative++;

    }else nul++;

    }
        System.out.println("Positiv: " + positive );
        System.out.println("Negativ: " + negative);
        System.out.println("Nul: " + nul);
        System.out.println("Du har skrevet tallene: ");
        for (int i = 0; i < antal; i++) {
            System.out.println(talListe[i]);
        }

}
        }


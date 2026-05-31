import java.util.InputMismatchException;
import java.util.Scanner;

public class Party {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Koliko pizza je naručeno?");
            int brojPizza = sc.nextInt();
            System.out.println("Koliko je ljudi na zabavi?");
            int brojLjudi = sc.nextInt();

            System.out.printf("Svaka osoba dobiva %d snita/e", izracunajSnite(brojPizza, brojLjudi));

        } catch (ArithmeticException e) {
            System.out.println("Greška: Ne možemo podijeliti pizzu na 0 ljudi.");
        } catch (InputMismatchException e) {
            System.out.println("Greška: Molimo unesite samo cijele brojeve.");
        }

        sc.close();
    }

    public static int izracunajSnite(int brojPizza, int brojLjudi) {
        return (brojPizza * 8) / brojLjudi;

    }
}

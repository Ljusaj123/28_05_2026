import java.util.InputMismatchException;
import java.util.Scanner;

public class Faktorijel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Unesite broj");
            int broj = sc.nextInt();

            System.out.printf("Faktorijel broja %d je %d", broj, racunajFaktorijel(broj));


        } catch (InputMismatchException e) {
            System.out.println("Greška: Molimo unesite samo cijele brojeve.");
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }

    public static int racunajFaktorijel(int broj) {
        if (broj < 0) {
            throw new ArithmeticException("Faktorijel se ne racuna za negativne brojeve");
        }
        int faktorijel = 1;

        for (int i = broj; i > 0; i--) {
            faktorijel *= i;
        }

        return faktorijel;
    }
}

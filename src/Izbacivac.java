import java.util.Scanner;

public class Izbacivac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Dobrodošli u Club Java.\nUnesite svoje godine:");
            int godine = sc.nextInt();

            provjeriDob(godine);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }

    public static void provjeriDob(int dob) {
        if (dob < 18) {
            throw new IllegalArgumentException("Premlad za ulazak.");
        }

        if (dob > 100) {
            throw new IllegalArgumentException("Osobna iskaznica izgleda lažno.");
        }

        System.out.println("Dobrodošli u klub!");
    }
}

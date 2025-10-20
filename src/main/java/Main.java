import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Menu wyboru działania
        System.out.println("Wybierz działanie:");
        System.out.println("1 - Suma");
        System.out.println("2 - Różnica");
        System.out.println("3 - Iloczyn");
        System.out.println("4 - Iloraz");

        int wybor = scanner.nextInt();

        // Wczytanie dwóch liczb zmiennoprzecinkowych
        System.out.print("Podaj pierwszą liczbę: ");
        double a = scanner.nextDouble();

        System.out.print("Podaj drugą liczbę: ");
        double b = scanner.nextDouble();

        // Wykonanie operacji zależnie od wyboru
        switch (wybor) {
            case 1:
                System.out.println("Suma: " + (a + b));
                break;
            case 2:
                System.out.println("Różnica: " + (a - b));
                break;
            case 3:
                System.out.println("Iloczyn: " + (a * b));
                break;
            case 4:
                if (b != 0) {
                    System.out.println("Iloraz: " + (a / b));
                } else {
                    System.out.println("Błąd: Nie można dzielić przez 0!");
                }
                break;
            default:
                System.out.println("Nieprawidłowy wybór!");
        }

        scanner.close();
    }
}
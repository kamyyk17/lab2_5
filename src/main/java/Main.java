public class Main {
    public static void main(String[] args) {
        System.out.println("Liczby parzyste od 0 do 100:");

        for (int i = 0; i <= 100; i++) {
            if (i % 2 == 0) { // sprawdzamy, czy liczba jest parzysta
                System.out.println(i);
            }
        }
    }
}
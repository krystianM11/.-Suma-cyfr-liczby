import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj liczbę: ");
        int liczba = scanner.nextInt();

        int suma = 0;

        while (liczba != 0) {
            suma = suma + (liczba % 10);
            liczba = liczba / 10;
        }

        System.out.println("Suma cyfr: " + suma);

        scanner.close();
    }
}

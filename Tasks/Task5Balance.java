import java.util.Scanner;

public class Task5Balance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Məbləğ yazın :");
        int mebleg = scanner.nextInt();

        int balans = 350;

        if (mebleg <= 0) {
            System.out.println("Sehv mebleg");
        } else if (mebleg > balans) {
            System.out.println("Vesait kifayet deyil");
        } else {
            System.out.println("Emeliyyat ugurludur");
        }
    }
}

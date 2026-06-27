import java.util.Scanner;

public class Task2EvenOdd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Eded daxil edin :");

        int eded = scanner.nextInt();

        if (eded == 0) {
            System.out.println("Sifira beraberdir");
        } else if (eded % 2 == 0) {
            System.out.println("Cutdur");
        } else {
            System.out.println("Tekdir");
        }
    }
}

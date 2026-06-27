import java.util.Scanner;

public class Lesson3Login {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter login :");
        String adminLogin = scanner.next();

        System.out.println("Enter Password :");
        int adminPassword = scanner.nextInt();

        if (adminLogin.equals("admin") && adminPassword == 12345) {
            System.out.println("Giriş uğurludur");
        } else if (!adminLogin.equals("admin")) {
            System.out.println("Login sehvdir");
        } else {
            System.out.println("Sifre sehvdir");
        }
    }
}

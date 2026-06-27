import java.util.Scanner;

public class Task4Ticket {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bilet varmi :");

        boolean bilet = scanner.nextBoolean();
        System.out.println("Yas daxil edin :");
        int yas = scanner.nextInt();

        if (yas >= 18 || yas < 18 && bilet) {
            System.out.println("Daxil ol");
        } else {
            System.out.println("Xos getdin");
        }
    }
}

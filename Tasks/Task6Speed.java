import java.util.Scanner;

public class Task6Speed {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Sürət:");
        int suret = scanner.nextInt();

        System.out.println("Kemer taxilmisdir? (true/false):");
        boolean kemer = scanner.nextBoolean();

        if (suret > 120 && !kemer) {
            System.out.println("2 bal");       
        } else if (suret > 120) {
            System.out.println("Suret cerimesi");
        } else if (!kemer) {
            System.out.println("Kemer cerimesi");
        } else {
            System.out.println("Cerime yoxdur");
        }
    }
}

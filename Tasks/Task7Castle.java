import java.util.Scanner;

public class Task7Castle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Level:");
        int level = scanner.nextInt();
        System.out.println("Qizil sayi:");
        int gold = scanner.nextInt();

        System.out.println("Acariniz var? (true/false):");
        boolean hasKey = scanner.nextBoolean();
        System.out.println("Axtarilirsiniz? (true/false):");
        boolean isWanted = scanner.nextBoolean();

        if (isWanted) {
            System.out.println("Qalaya giris qadagandir");
        } else if (level > 15 && hasKey == true) {
            System.out.println("Qalaya daxil oldunuz");
        } else if (level > 15 && gold >= 500) {
            System.out.println("Acariniz yoxdur amma qapini satin aldiniz");
        } else if (level < 5 || gold < 100) {
            System.out.println("Cox zeifsiniz. Daha cox mesq edin");
        } else if (gold > 100 && !hasKey && gold < 500) {
            System.out.println("Qapini acmaq ucun kifayet qeder qiziliniz yoxdur");
        } else {
            System.out.println("sertler odenmir");
        }
    }
}

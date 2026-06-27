import java.util.Scanner;

public class Task8Scholarship {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ortalama:");
        int average = scanner.nextInt();
        System.out.println("Davamiyyet:");
        int attendance = scanner.nextInt();

        boolean hasDisciplinePenalty = false;

        if (hasDisciplinePenalty) {
            System.out.println("Teqaud ala bilmezsiniz");
        } else if (average > 90 && attendance > 75) {
            System.out.println("Tam teqaud qazandiniz");
        } else if (average > 75 && attendance > 85) {
            System.out.println("Qismen teqaud qazandiniz");
        } else if (average < 50 || attendance < 50) {
            System.out.println("Akademik risk qrupundasiniz");
        } else if (hasDisciplinePenalty && average > 60) {
            System.out.println("Teqaud qazanmadiniz, amma neticeleriniz yaxsidir");
        } else {
            System.out.println("Neticeler kifayet etmir");
        }
    }
}

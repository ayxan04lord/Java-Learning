import java.util.Scanner;

public class Practice4EvenOddCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Eded daxil et: ");
        int n = sc.nextInt();

        int cut = 0;
        int tek = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                cut++;
            } else {
                tek++;
            }
        }

        System.out.println("Cutlerin sayi: " + cut);
        System.out.println("Teklerin sayi: " + tek);
    }
}

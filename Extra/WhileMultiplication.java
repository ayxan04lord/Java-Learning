import java.util.Scanner;

public class WhileMultiplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("enter number:");
        int a = scanner.nextInt();

        int i = 1;
        while (i <= 10) {
            System.out.println(a + "*" + i + "=" + a * i);
            i++;
        }
    }
}

public class AccountAccess {
    public static void main(String[] args) {
        boolean accountStatus = true;
        boolean parentAccess = false;
        int age = 14;

        if (age >= 18 && accountStatus || (age < 18 && accountStatus && parentAccess)) {
            System.out.println("Oyuna giris etdiniz");
        } else {
            System.out.println("Alinmadi");
        }
    }
}

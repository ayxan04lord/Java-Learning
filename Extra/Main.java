public class Main {
    public static void main(String[] args) {
        // Ədəd yoxlaması
        int sayi = 75;

        System.out.println("Sayi: " + sayi);

        if (sayi > 0) {
            System.out.println("Sayi müsbətdir.");
        } else if (sayi < 0) {
            System.out.println("Sayi mənfidir.");
        } else {
            System.out.println("Sayi sıfırdır.");
        }

        // Not qiymətləndirmə
        int not = 75;

        System.out.println("\nNot: " + not);

        if (not >= 90) {
            System.out.println("Qiymət: A (Əla)");
        } else if (not >= 80) {
            System.out.println("Qiymət: B (Yaxşı)");
        } else if (not >= 70) {
            System.out.println("Qiymət: C (Orta)");
        } else if (not >= 60) {
            System.out.println("Qiymət: D (Kafi)");
        } else {
            System.out.println("Qiymət: F (Qeyri-kafi)");
        }

        // Yaş yoxlaması
        int yas = 20;

        System.out.println("\nYas: " + yas);

        if (yas < 18) {
            System.out.println("Yetkinlik yaşına çatmamışsınız.");
        } else if (yas >= 18 && yas < 65) {
            System.out.println("Yetkin bir fərdsınız.");
        } else {
            System.out.println("Pensiya yaşındasınız.");
        }
    }
}

public class Task1Discount {
    public static void main(String[] args) {
        boolean kart = false;
        int alis = 300;

        if (kart == true && alis > 100) {
            System.out.println("20 % endirim");
        } else if (kart == false && alis > 100) {
            System.out.println("10 % endirim");
        } else {
            System.out.println("Endirim yoxdur");
        }
    }
}

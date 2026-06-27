public class Practice5Array2D {
    public static void main(String[] args) {
        String[][] humans = {
                {"adil", "ayxan", "aysen"},
                {"omer", "seadet"},
                {"seadet"}
        };

        int count = 0;

        for (int i = 0; i < humans.length; i++) {
            for (int j = 0; j < humans[i].length; j++) {
                if (humans[i][j].equals("seadet")) {
                    count++;
                }
            }
        }

        System.out.println("seadet-in sayi: " + count);
    }
}

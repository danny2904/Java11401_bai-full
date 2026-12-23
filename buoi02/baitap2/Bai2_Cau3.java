public class Bai2_Cau3 {
    public static void main(String[] args) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) System.out.print("*");
            System.out.println();
        }
        System.out.println();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++)
                System.out.print(i == 0 || i == 3 || j == 0 || j == 4 ? "*" : " ");
            System.out.println();
        }
    }
}

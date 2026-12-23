import java.util.Scanner;

public class Bai5_Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][4];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 4; j++) m[i][j] = sc.nextInt();

        int[] tongDong = new int[3], tongCot = new int[4];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 4; j++) {
                tongDong[i] += m[i][j];
                tongCot[j] += m[i][j];
            }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) System.out.print(m[i][j] + "\t");
            System.out.println("| " + tongDong[i]);
        }
        System.out.println("Tong cot:");
        for (int j = 0; j < 4; j++) System.out.print(tongCot[j] + "\t");
        System.out.println();
    }
}

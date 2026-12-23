import java.util.Scanner;

public class Bai3_Cau1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        double s = 0;
        int i = 1;
        while (i <= n) {
            s += 1.0 / i;
            i++;
        }
        System.out.println("S = " + s);
    }
}

import java.util.Scanner;

public class Bai2_Cau2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n (n <= 20): ");
        int n = sc.nextInt();
        int f0 = 0, f1 = 1, fn = 0;
        if (n == 0) fn = 0;
        else if (n == 1) fn = 1;
        else {
            for (int i = 2; i <= n; i++) {
                fn = f0 + f1;
                f0 = f1;
                f1 = fn;
            }
        }
        System.out.println("F(" + n + ") = " + fn);
    }
}

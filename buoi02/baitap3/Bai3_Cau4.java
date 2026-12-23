import java.util.Scanner;

public class Bai3_Cau4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so nguyen: ");
        int n = sc.nextInt();
        int so = Math.abs(n);
        System.out.print(n + " = ");
        boolean dau = true;
        while (so > 1) {
            int p = 2;
            while (so % p != 0) p++;
            if (!dau) System.out.print(" x ");
            System.out.print(p);
            dau = false;
            so /= p;
        }
        System.out.println();
    }
}

import java.util.Scanner;

public class Bai3_Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so nguyen: ");
        int n = sc.nextInt();
        int so = Math.abs(n), tong = 0;
        do {
            tong += so % 10;
            so /= 10;
        } while (so > 0);
        System.out.println("Tong cac chu so = " + tong);
    }
}

import java.util.Scanner;

public class Bai5_Cau2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so nguyen: ");
        int n = sc.nextInt();
        long tong = 0;
        for (int i = 1; i <= 20; i++) tong += (long) n * i;
        System.out.println("Tong cac tich = " + tong);
    }
}

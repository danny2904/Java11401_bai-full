import java.util.Scanner;

public class Bai4_Cau2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        boolean dx = true;
        for (int i = 0; i < n / 2; i++)
            if (a[i] != a[n - 1 - i]) { dx = false; break; }
        System.out.println(dx ? "Mang doi xung" : "Mang khong doi xung");
    }
}

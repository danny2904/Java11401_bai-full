import java.util.Scanner;

public class Bai4_Cau4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        // a) Hien thi mang
        for (int x : a) System.out.print(x + " ");
        System.out.println();

        // b) Dem phan tu chan
        int demChan = 0;
        for (int x : a) if (x % 2 == 0) demChan++;
        System.out.println("So phan tu chan: " + demChan);

        // c) Tim x
        System.out.print("Nhap x: ");
        int x = sc.nextInt();
        boolean thay = false;
        for (int i = 0; i < n; i++) if (a[i] == x) { thay = true; break; }
        System.out.println(thay ? "Co " + x + " trong mang" : "Khong co " + x + " trong mang");

        // d) Tim lon nhat, nho nhat
        int max = a[0], min = a[0];
        for (int v : a) { if (v > max) max = v; if (v < min) min = v; }
        System.out.println("Lon nhat: " + max + " | Nho nhat: " + min);
    }
}

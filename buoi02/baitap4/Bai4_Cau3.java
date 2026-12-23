import java.util.Scanner;

public class Bai4_Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int slMax = 0, gtMax = a[0];
        for (int i = 0; i < n; i++) {
            int dem = 0;
            for (int j = 0; j < n; j++) if (a[j] == a[i]) dem++;
            if (dem > slMax) { slMax = dem; gtMax = a[i]; }
        }
        System.out.println("Xuat hien nhieu nhat: " + gtMax + " (" + slMax + " lan)");
    }
}

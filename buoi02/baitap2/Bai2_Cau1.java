import java.util.Scanner;

public class Bai2_Cau1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        int s = 0;
        for (int i = (n % 2 == 0 ? 2 : 1); i <= n; i += 2) s += i;
        System.out.println("S = " + s);
    }
}

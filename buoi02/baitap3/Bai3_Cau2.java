import java.util.Scanner;

public class Bai3_Cau2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        System.out.print("Cac uoc so cua " + n + ": ");
        int i = 1;
        while (i <= n) {
            if (n % i == 0) System.out.print(i + " ");
            i++;
        }
        System.out.println();
    }
}

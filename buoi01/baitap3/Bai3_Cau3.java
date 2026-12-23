import java.util.Scanner;

public class Bai3_Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap a, b: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("a > 5 va b < 0: " + (a > 5 && b < 0));
        System.out.println("a <= b va b < 10: " + (a <= b && b < 10));
    }
}

import java.util.Scanner;

public class Bai3_Cau1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap a, b: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Tong: " + (a + b));
        System.out.println("Hieu: " + (a - b));
        System.out.println("Tich: " + (a * b));
        System.out.println("Phan du: " + (a % b));
        System.out.println("Thuong nguyen: " + (a / b));
    }
}

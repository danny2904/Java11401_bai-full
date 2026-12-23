import java.util.Scanner;

public class Bai1_Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap a b c: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        if (a > 0 && b > 0 && c > 0 && a + b > c && a + c > b && b + c > a)
            System.out.println("La ba canh cua mot tam giac");
        else
            System.out.println("Khong phai ba canh cua mot tam giac");
    }
}

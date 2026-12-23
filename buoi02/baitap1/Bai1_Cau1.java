import java.util.Scanner;

public class Bai1_Cau1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap mot so nguyen: ");
        int n = sc.nextInt();
        if (n >= 0) System.out.println("Day la so nguyen duong");
        else        System.out.println("Day la so nguyen am");
    }
}

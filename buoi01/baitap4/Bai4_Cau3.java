import java.util.Scanner;

public class Bai4_Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten: ");
        String hoTen = sc.nextLine();
        System.out.print("Nhap tuoi: ");
        int tuoi = sc.nextInt();
        sc.nextLine();                 // bo ky tu xuong dong con thua sau nextInt()
        System.out.print("Nhap ten lop: ");
        String lop = sc.nextLine();
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Lop: " + lop);
    }
}

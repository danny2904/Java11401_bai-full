import java.util.Locale;
import java.util.Scanner;

public class Bai4_TinhTien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);   // go don gia bang dau cham (12.5)
        System.out.print("Nhap ho ten: ");
        String hoTen = sc.nextLine();
        System.out.print("Nhap so luong: ");
        int soLuong = sc.nextInt();
        System.out.print("Nhap don gia: ");
        double donGia = sc.nextDouble();

        double tienHang = soLuong * donGia;
        double vat = tienHang * 0.08;
        System.out.println("Khach: " + hoTen);
        System.out.println("Tien hang: " + tienHang);
        System.out.println("VAT 8%: " + vat);
        System.out.println("Tong cong: " + (tienHang + vat));
    }
}

import java.util.Scanner;

public class XuLyTen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten: ");
        String hoTen = sc.nextLine();

        System.out.println("Do dai truoc khi trim: " + hoTen.length());
        String ten = hoTen.trim();
        System.out.println("Do dai sau khi trim: " + ten.length());

        String[] tu = ten.split("\\s+");
        System.out.println("Tu cuoi cung: " + tu[tu.length - 1]);
        System.out.println("Ten dao nguoc: " + new StringBuilder(ten).reverse());
        System.out.println("Ten la An? " + ten.equalsIgnoreCase("An"));
    }
}

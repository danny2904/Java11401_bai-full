import java.util.Scanner;

public class Bai1_Cau2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so 2..8: ");
        int ngay = sc.nextInt();
        switch (ngay) {
            case 2: System.out.println("Thu 2"); break;
            case 3: System.out.println("Thu 3"); break;
            case 4: System.out.println("Thu 4"); break;
            case 5: System.out.println("Thu 5"); break;
            case 6: System.out.println("Thu 6"); break;
            case 7: System.out.println("Thu 7"); break;
            case 8: System.out.println("Chu nhat"); break;
            default: System.out.println("Khong hop le");
        }
    }
}

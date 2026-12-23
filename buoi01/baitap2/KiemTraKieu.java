public class KiemTraKieu {
    public static void main(String[] args) {
        // Doan 1: chia nguyen (int) va chia thuc (double)
        int x = 9 / 2;
        double y = 9 / 2.0;
        System.out.println(x);          // 4
        System.out.println(y);          // 4.5

        // Doan 2: ep kieu tuong minh tu double sang int (bo phan le)
        System.out.println((int) 3.99); // 3

        // Doan 3: char + int -> int (ma ASCII cua 'A' la 65)
        char c = 'A';
        System.out.println(c + 1);      // 66
    }
}

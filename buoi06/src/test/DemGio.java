package test;

/**
 * Buổi 6, Bài tập 4 — đồng hồ chờ món: in 5 về 1 mỗi giây rồi báo món đã sẵn sàng.
 * run() của Runnable chạy trên luồng mới khi gọi Thread.start(); nếu gọi run() trực tiếp
 * thì nó chạy trên luồng chính như một lời gọi phương thức bình thường.
 * Biến static dem dùng cho phần đếm: tangDem() có synchronized nên an toàn khi hai luồng cùng gọi.
 */
public class DemGio implements Runnable {
    /** Biến đếm dùng chung cho hai luồng ở bài tập 4 — mỗi luồng tăng 1000 lần. */
    public static int dem = 0;

    private final String nhan;

    public DemGio() {
        this("Doi mon");
    }

    public DemGio(String nhan) {
        this.nhan = nhan;
    }

    /** Tăng biến dem an toàn cho nhiều luồng: cả phương thức static synchronized khoá DemGio.class. */
    public static synchronized void tangDem() {
        dem++;
    }

    @Override
    public void run() {
        for (int giay = 5; giay >= 1; giay--) {
            System.out.println(nhan + ": con " + giay + " giay...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Da huy cho mon");
                return;
            }
        }
        System.out.println(nhan + ": Mon da san sang!");
    }
}

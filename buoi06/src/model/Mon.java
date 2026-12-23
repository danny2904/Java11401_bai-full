package model;

/**
 * Buổi 4–5 — lớp trừu tượng của một món trong thực đơn.
 * Bài tập 2: tinhGia() là phương thức trừu tượng; DoAn trả giá gốc, DoUong nhân hệ số size.
 * Bài tập 4: implements Comparable<Mon> để Collections.sort() sắp theo tinhGia(),
 * giá bằng nhau thì so tên bỏ hoa thường bằng compareToIgnoreCase.
 */
public abstract class Mon implements Comparable<Mon> {
    protected String ma;
    protected String ten;
    protected double giaGoc;
    protected boolean conBan;

    public Mon() {
    }

    public Mon(String ma, String ten, double giaGoc) {
        this(ma, ten, giaGoc, true);
    }

    public Mon(String ma, String ten, double giaGoc, boolean conBan) {
        this.ma = ma;
        this.ten = ten;
        this.giaGoc = giaGoc;
        this.conBan = conBan;
    }

    public String getMa() { return ma; }
    public String getTen() { return ten; }
    public double getGiaGoc() { return giaGoc; }
    public boolean isConBan() { return conBan; }

    public void setTen(String ten) { this.ten = ten; }
    public void setGiaGoc(double giaGoc) { this.giaGoc = giaGoc; }
    public void setConBan(boolean conBan) { this.conBan = conBan; }

    /** Giá bán thật của món — lớp con bắt buộc cài đặt. */
    public abstract double tinhGia();

    public void inMon() {
        System.out.println("Mon: " + ma + " - " + ten);
    }

    // --- Bài tập 4 buổi 4: ba bản inGia() nạp chồng, giữ lại cho đủ cây lớp ---
    public void inGia() {
        System.out.println("Gia goc: " + giaGoc);
    }

    public void inGia(double heSo) {
        System.out.println("Gia sau he so " + heSo + ": " + (giaGoc * heSo));
    }

    public void inGia(String nhan) {
        System.out.println(nhan + ": " + giaGoc);
    }

    @Override
    public String toString() {
        return ma + " - " + ten + " - " + tinhGia();
    }

    /** Sắp tăng dần theo giá bán; hoà giá thì so tên không phân biệt hoa thường. */
    @Override
    public int compareTo(Mon khac) {
        int so = Double.compare(this.tinhGia(), khac.tinhGia());
        if (so != 0) {
            return so;
        }
        String ten1 = this.ten == null ? "" : this.ten;
        String ten2 = khac.ten == null ? "" : khac.ten;
        return ten1.compareToIgnoreCase(ten2);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Mon)) return false;
        Mon khac = (Mon) o;
        return ma != null && ma.equals(khac.ma);
    }
}

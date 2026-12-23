package model;

public class DoUong extends Mon {
    private String size;

    public DoUong() {
    }

    public DoUong(String ma, String ten, double giaGoc, String size) {
        super(ma, ten, giaGoc, true);
        this.size = size;
        System.out.println("[DoUong] khoi tao " + ma);
    }

    public String getSize() { return size; }

    @Override
    public String toString() {
        return super.toString() + " - " + size;
    }

    @Override
    public void inGia() {
        System.out.println("Gia goc (" + size + "): " + giaGoc);
    }
}
